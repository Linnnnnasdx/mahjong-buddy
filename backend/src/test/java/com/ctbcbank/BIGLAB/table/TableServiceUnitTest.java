package com.ctbcbank.BIGLAB.table;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import com.ctbcbank.BIGLAB.join.repository.JoinRequestRepository;
import com.ctbcbank.BIGLAB.table.dto.TableListDto;
import com.ctbcbank.BIGLAB.table.dto.TableRequest;
import com.ctbcbank.BIGLAB.table.repository.TableMemberRepository;
import com.ctbcbank.BIGLAB.table.repository.TableRepository;
import com.ctbcbank.BIGLAB.table.service.TableService;
import com.ctbcbank.BIGLAB.user.User;
import com.ctbcbank.BIGLAB.user.UserRepository;


@ExtendWith(MockitoExtension.class)
class TableServiceUnitTest {
	@Mock
	TableRepository repo;
	@Mock
	TableMemberRepository memberRepo;
	@Mock
	JoinRequestRepository joinRepo;
	@Mock
	UserRepository userRepo;
	@InjectMocks
	TableService service; // 把三個 mock 注入 TableService

	// 測 create() 成功
	@Test
	void create_success() {
		// GIVEN
		Long ownerId = 1L;
		User owner = new User();
		owner.setId(ownerId);
		owner.setNickname("Alice");
		when(userRepo.findById(ownerId)).thenReturn(Optional.of(owner));
		when(repo.save(any(Table.class))).thenAnswer(inv -> {
			Table t = inv.getArgument(0);
			ReflectionTestUtils.setField(t, "id", 100L); // 模擬 DB 自動回填 PK
			return t;
		});
		when(memberRepo.countByTableId(100L)).thenReturn(1);
		TableRequest req = new TableRequest("週末", "長春路100號", LocalDateTime.of(2025, 5, 10, 14, 0), "50/20 兩圈");
		TableListDto dto = service.create(req, ownerId);
		assertThat(dto.id()).isEqualTo(100L);
		assertThat(dto.title()).isEqualTo("週末");
		assertThat(dto.currentMembers()).isEqualTo(1);
		verify(repo).save(any(Table.class));
		verify(memberRepo).save(any(TableMember.class));
	}

	// 測 listOpen()
	@Test
	void listOpen_returnsOnlyOpenTables() {
		Table t = new Table();
		t.setId(5L);
		t.setTitle("找長期牌咖");
		t.setAddress("林森北路");
		t.setStartTime(LocalDateTime.now());
		t.setStatus(Table.Status.OPEN);
		when(repo.findByStatus(Table.Status.OPEN)).thenReturn(List.of(t));
		when(memberRepo.countByTableId(5L)).thenReturn(2);
		List<TableListDto> list = service.listOpen();
		assertThat(list).hasSize(1);
		assertThat(list.get(0).id()).isEqualTo(5L);
		assertThat(list.get(0).status()).isEqualTo("OPEN");
	}

	// 測 detail() 找不到拋例外
	@Test
   void detail_notFound_throws() {
       when(repo.findById(99L)).thenReturn(Optional.empty());
       assertThatThrownBy(() -> service.detail(99L,99L))
           .isInstanceOf(NoSuchElementException.class)
           .hasMessageContaining("牌局不存在");
   }

	// 測 update() 非房主拒絕
	@Test
	void update_notOwner_throws() {
		Table t = new Table();
		ReflectionTestUtils.setField(t, "id", 7L);
		User owner = new User();
		owner.setId(1L);
		t.setOwner(owner);
		when(repo.findById(7L)).thenReturn(Optional.of(t));
		TableRequest req = new TableRequest("改標題", "改地址", LocalDateTime.now().plusDays(1), "改規則");
		assertThatThrownBy(() -> service.update(7L, req, 2L)) // 呼叫者 id = 2 不是房主
				.isInstanceOf(IllegalStateException.class).hasMessageContaining("只有房主可編輯");
	}

	// 測 delete() 房主可刪
	@Test
	void delete_owner_success() {
		Table t = new Table();
		ReflectionTestUtils.setField(t, "id", 8L);
		User owner = new User();
		owner.setId(3L);
		t.setOwner(owner);
		when(repo.findById(8L)).thenReturn(Optional.of(t));
		service.delete(8L, 3L);
		verify(repo).delete(t);
	}
}
