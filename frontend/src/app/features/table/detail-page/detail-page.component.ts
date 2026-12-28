import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { JoinRequestService } from '../../join-request/join-request.service';
import { TableDetailDto } from '../table-detail-dto.model';
import { TableService } from '../table/table.service';

@Component({
  standalone: true,
  selector: 'app-table-detail-page',
  imports: [CommonModule, RouterLink],
  templateUrl: './detail-page.component.html',
  styleUrls: ['./detail-page.component.css'],
})
export class DetailPageComponent {
  d!: TableDetailDto;
  loading = true;
  errMsg = '';
  sucMsg = '';
  constructor(
    private route: ActivatedRoute,
    private svc: TableService,
    private joinSvc: JoinRequestService,
    private router: Router
  ) {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.svc.detail(id).subscribe({
      next: (dto) => {
        this.d = dto;
        this.loading = false;
      },
      error:(e) =>{
        switch(e.error){
          case '牌局不存在':
            alert('此牌局不存在!');
            this.router.navigate(['/tables']);
            break;
          default:
            alert('載入失敗');
            this.router.navigate(['/tables']);
      }
      }
    });
  }

  onRequestJoin() {
    if (!confirm('確定要申請加入此牌桌?')) return;
    this.joinSvc.request(this.d!.id).subscribe({
      next: () => {
        alert('申請已送出 !');
        console.log('申請送出成功');
      },
      error: (e) => {
        switch (e.error) {
          case '房主無法申請加入自己的房間':
            alert('房主無法申請加入自己的房間');
            break;

          case '別急哥們，再等等...':
            alert('別急哥們，再等等...');
            break;

          case '不能對被拒絕加入申請的房間再次送出申請':
            alert('不能對被拒絕加入申請的房間，再次送出申請');
            break;

          default:
            alert('申請送出失敗');
        }
      },
    });
  }

  onQuit() {
    if (!confirm('確定要退出此牌桌?')) return;
    this.svc.quit(this.d!.id).subscribe({
      next: () => {
        console.log('退出成功');
        alert('已退出牌桌');
        this.router.navigate(['/tables/joined']);
      },
      error: () => {
        console.log('退出失敗');
        alert('退出牌桌失敗');
      },
    });
  }
}
