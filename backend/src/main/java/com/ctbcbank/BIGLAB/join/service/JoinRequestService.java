package com.ctbcbank.BIGLAB.join.service;

import java.time.Instant;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ctbcbank.BIGLAB.join.JoinRequest;
import com.ctbcbank.BIGLAB.join.dto.JoinRequestDecision;
import com.ctbcbank.BIGLAB.join.dto.JoinRequestDto;
import com.ctbcbank.BIGLAB.join.dto.JoinRequestView;
import com.ctbcbank.BIGLAB.join.repository.JoinRequestRepository;
import com.ctbcbank.BIGLAB.notification.Notification.NotificationType;
import com.ctbcbank.BIGLAB.notification.repository.NotificationRepository;
import com.ctbcbank.BIGLAB.notification.service.NotificationService;
import com.ctbcbank.BIGLAB.table.Table;
import com.ctbcbank.BIGLAB.table.TableMember;
import com.ctbcbank.BIGLAB.table.repository.TableMemberRepository;
import com.ctbcbank.BIGLAB.table.repository.TableRepository;
import com.ctbcbank.BIGLAB.user.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JoinRequestService {
	private final JoinRequestRepository repo;
	private final TableRepository tableRepo;
	private final TableMemberRepository memberRepo;
	private final UserRepository userRepo;
	private final NotificationService notificationService;
	private final NotificationRepository notificationRepo;

	// 玩家送出申請
	public Long request(JoinRequestDto dto) {
		Table table = tableRepo.findById(dto.tableId()).orElseThrow(() -> new NoSuchElementException("牌局不存在"));
		Long userId = dto.userId();
		if (table.getOwner().getId().equals(userId)) {
			throw new IllegalStateException("房主無法申請加入自己的房間");
		}
		if (repo.existsByTableIdAndUserIdAndStatus(dto.tableId(), userId, JoinRequest.Status.PENDING)) {
			throw new IllegalStateException("別急哥們，再等等...");
		}
		if (repo.existsByTableIdAndUserIdAndStatus(dto.tableId(), userId, JoinRequest.Status.REJECTED)) {
			throw new IllegalStateException("不能對被拒絕加入申請的房間再次送出申請");
		}
		JoinRequest jr = JoinRequest.builder().table(table).user(userRepo.getReferenceById(userId))
				.status(JoinRequest.Status.PENDING).requestedAt(Instant.now()).build();
		jr = repo.save(jr);
		
		// 通知房主有新的加入申請
		String msg = String.format("使用者 [%s] 申請加入你的 [%s] 牌局",jr.getUser().getNickname(), table.getTitle());
		notificationService.create(
				table.getOwner().getId(),
				NotificationType.REQUEST_SUBMITTED,
				jr.getId(),
				table.getId(),
				msg);
		
		return jr.getId();
	}

	// 房主查看該房間的待審核申請清單
	public List<JoinRequestView> listPending(Long tableId, Long ownerId) {
		Table table = tableRepo.findById(tableId).orElseThrow(() -> new NoSuchElementException("牌局不存在"));
		if (!table.getOwner().getId().equals(ownerId)) {
			throw new IllegalStateException("只有房主可以查看申請");
		}
		return repo.findByTableIdAndStatus(tableId, JoinRequest.Status.PENDING).stream()
				.map(jr -> new JoinRequestView(jr.getId(), jr.getUser().getId(), jr.getUser().getNickname(),
						jr.getRequestedAt()))
				.toList();
	}

	// 房主接受或拒絕申請
	@Transactional
	public void decide(Long tableId, JoinRequestDecision dto, Long ownerId) {
		JoinRequest jr = repo.findById(dto.requestId()).orElseThrow(() -> new NoSuchElementException("申請不存在"));
		Table table = jr.getTable();
		if (!table.getOwner().getId().equals(ownerId)) {
			throw new IllegalStateException("只有房主可審核");
		}
		
		// 更新申請狀態
		boolean approved = dto.approve();
		jr.setStatus(dto.approve() ? JoinRequest.Status.APPROVED : JoinRequest.Status.REJECTED);
		jr.setDecidedAt(Instant.now());
		jr.setDecidedBy(ownerId);
		repo.save(jr);
		
		// 批准的話，加入TableMember
		if (approved) {
			TableMember m = new TableMember();
			m.setTable(table);
			m.setUser(jr.getUser());
			m.setRole(TableMember.Role.MEMBER); // 角色為參加者
			memberRepo.save(m);
			// 超過上限(>4)自動關閉
			if (memberRepo.countByTableId(tableId) >= table.getMaxSlots()) {
				table.setStatus(Table.Status.CLOSED);
				tableRepo.save(table);
				
				// 人滿後拒絕所有joinRequest
				List<JoinRequest> pendings = repo.findByTableIdAndStatus(
						tableId, JoinRequest.Status.PENDING);
				for(JoinRequest pending : pendings) {
					pending.setStatus(JoinRequest.Status.REJECTED);
					pending.setDecidedAt(Instant.now());
					pending.setDecidedBy(ownerId);
				}
				repo.saveAll(pendings);
						
			}
		}
		
		// 通知申請人審核後的結果
		String msg2 = approved
				? String.format("您對[%s]的加入申請已被房主[%s]批准", jr.getTable().getTitle(),jr.getTable().getOwner().getNickname())
				: String.format("您對[%s]的加入申請已被房主[%s]拒絕", jr.getTable().getTitle(),jr.getTable().getOwner().getNickname());
		notificationService.create(
				jr.getUser().getId(),
				approved 
					? NotificationType.REQUEST_APPROVED 
					: NotificationType.REQUEST_REJECTED,
				jr.getId(),
				table.getId(),
				msg2);
		repo.save(jr);
	}
}
