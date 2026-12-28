package com.ctbcbank.BIGLAB.table.service;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ctbcbank.BIGLAB.join.repository.JoinRequestRepository;
import com.ctbcbank.BIGLAB.notification.Notification.NotificationType;
import com.ctbcbank.BIGLAB.notification.repository.NotificationRepository;
import com.ctbcbank.BIGLAB.notification.service.NotificationService;
import com.ctbcbank.BIGLAB.table.Table;
import com.ctbcbank.BIGLAB.table.TableMember;
import com.ctbcbank.BIGLAB.table.dto.TableDetailDto;
import com.ctbcbank.BIGLAB.table.dto.TableListDto;
import com.ctbcbank.BIGLAB.table.dto.TableRequest;
import com.ctbcbank.BIGLAB.table.repository.TableMemberRepository;
import com.ctbcbank.BIGLAB.table.repository.TableRepository;
import com.ctbcbank.BIGLAB.table.spec.TableSpecs;
import com.ctbcbank.BIGLAB.user.User;
import com.ctbcbank.BIGLAB.user.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TableService {

	private final TableRepository repo;
	private final TableMemberRepository memberRepo;
	private final UserRepository userRepo;
	private final JoinRequestRepository joinRepo;
	private final NotificationRepository notiRepo;
	private final NotificationService notiService;

	// 建立
	@Transactional
	public TableListDto create(TableRequest r, Long uid) {
		User owner = userRepo.findById(uid).orElseThrow(() -> new NoSuchElementException("使用者不存在"));
		Table t = new Table();
		t.setOwner(owner);
		t.setTitle(r.title());
		t.setAddress(r.address());
		t.setStartTime(r.startTime());
		t.setRuleNote(r.ruleNote());
		t.setMaxSlots(4);
		repo.save(t);
		// 房主自動加入成員表
		TableMember m = new TableMember();
		m.setTable(t);
		m.setUser(owner);
		m.setRole(TableMember.Role.OWNER);
		memberRepo.save(m);

		int members = memberRepo.countByTableId(t.getId());
		if (members >= t.getMaxSlots()) {
			t.setStatus(Table.Status.CLOSED);
			repo.save(t);
		}
		return toListDto(t, members);
	}

	// 列出開放中牌局（含目前人數）
	@Transactional
	public List<TableListDto> listOpen() {
		return repo.findByStatus(Table.Status.OPEN).stream().map(t -> {
			int members = memberRepo.countByTableId(t.getId());
			return toListDto(t, members);
		}).toList();
	}

	// 詳細
	@Transactional
	public TableDetailDto detail(Long tableId, Long userId) {
		Table t = repo.findById(tableId).orElseThrow(() -> new NoSuchElementException("牌局不存在"));
		int members = memberRepo.countByTableId(tableId);
		String role = userId.equals(t.getOwner().getId()) ? "OWNER"
				: memberRepo.existsByTableIdAndUserId(tableId, userId) ? "MEMBER" : "GUEST";
		return toDetailDto(t, members, role);
	}

	// 修改：僅房主可改，且當前人數須 < 4
	@Transactional
	public TableListDto update(Long id, TableRequest r, Long uid) {
		Table t = repo.findById(id).orElseThrow(() -> new NoSuchElementException("牌局不存在"));
		if (!t.getOwner().getId().equals(uid))
			throw new IllegalStateException("只有房主可編輯");
		t.setTitle(r.title());
		t.setAddress(r.address());
		t.setStartTime(r.startTime());
		t.setRuleNote(r.ruleNote());
		repo.save(t);

		int members = memberRepo.countByTableId(id);
		if (members >= t.getMaxSlots())
			throw new IllegalStateException("成員已滿，無法修改");
		return toListDto(t, members);
	}

	// 刪除：僅房主可刪除
	@Transactional
	public void delete(Long tableId, Long ownerId) {
		Table t = repo.findById(tableId).orElseThrow(() -> new NoSuchElementException("牌局不存在"));
		if (!t.getOwner().getId().equals(ownerId))
			throw new IllegalStateException("只有房主可刪除");
		List<Long> memberIds = memberRepo.findByTableId(tableId).stream().map(tm -> tm.getUser().getId())
				.filter(id -> !id.equals(ownerId)).toList();
		String msg = "房主已刪除牌桌「" + t.getTitle() + "」";
		for (Long uid : memberIds) {
			notiService.create(uid, NotificationType.TABLE_DELETE, null, tableId, msg);
		}
//		notiRepo.deleteByReferenceTableId(tableId);
		memberRepo.deleteByTableId(tableId);
		joinRepo.deleteByTableId(tableId);
		repo.delete(t);
	}

	// 搜尋
	@Transactional
	public List<TableListDto> search(String kw, LocalDate date) {
		Specification<Table> spec = Specification.where(TableSpecs.keywordLike(kw)).and(TableSpecs.dateEquals(date))
				.and((root, q, cb) -> cb.equal(root.get("status"), Table.Status.OPEN));
		return repo.findAll(spec).stream().map(t -> {
			int members = memberRepo.countByTableId(t.getId());
			return toListDto(t, members);
		}).toList();
	}

	// 使用者建立的牌桌列表
	@Transactional
	public List<TableListDto> listByOwner(Long ownerId) {
		var owner = userRepo.findById(ownerId).orElseThrow(() -> new NoSuchElementException("使用者不存在"));
		return repo.findByOwner(owner).stream().map(t -> {
			int members = memberRepo.countByTableId(t.getId());
			return toListDto(t, members);
		}).toList();
	}

	// 使用者已加入的牌桌列表
	@Transactional
	public List<TableListDto> listJoined(Long userId) {
		return memberRepo.findByUserId(userId).stream().map(m -> {
			var t = m.getTable();
			int members = memberRepo.countByTableId(t.getId());
			return toListDto(t, members);
		}).toList();
	}

	// 參加者退出房間
	@Transactional
	public void quit(Long tableId, Long userId) {
		Table t = repo.findById(tableId).orElseThrow(() -> new NoSuchElementException("牌局不存在"));
		if (t.getOwner().getId().equals(userId))
			throw new IllegalStateException("房主不能退出自己建立的房間");
		long deleted = memberRepo.deleteByTableIdAndUserId(tableId, userId);
		if (deleted == 0)
			throw new IllegalStateException("你沒加入此牌局");
		int members = memberRepo.countByTableId(tableId);
		if (members < t.getMaxSlots()) {
			t.setStatus(Table.Status.OPEN);
		}

		String nickname = userRepo.findById(userId).orElseThrow().getNickname();
		String msg = String.format("使用者 [%s] 已退出您的 [%s] 牌局", nickname, t.getTitle());
		notiService.create(t.getOwner().getId(), NotificationType.MEMBER_LEFT, null, tableId, msg);
	}

	// DTO
	private TableListDto toListDto(Table t, int members) {
		return new TableListDto(t.getId(), t.getTitle(), t.getAddress(), t.getStartTime(), members,
				t.getStatus().name());
	}

	private TableDetailDto toDetailDto(Table t, int members, String role) {
		return new TableDetailDto(t.getId(), t.getTitle(), t.getAddress(), t.getStartTime(), members, t.getRuleNote(),
				t.getOwner().getNickname(), t.getStatus().name(), role);
	}
}
