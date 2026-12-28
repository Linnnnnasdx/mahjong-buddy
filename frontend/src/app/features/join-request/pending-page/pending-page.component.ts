import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { JoinRequestDecision, JoinRequestView } from '../join-request-dto';
import { JoinRequestService } from '../join-request.service';

@Component({
  selector: 'app-pending-page',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './pending-page.component.html',
  styleUrl: './pending-page.component.css',
})
export class PendingPageComponent {
  tableId!: number;
  requests: JoinRequestView[] = [];
  loading = true;

  constructor(
    private route: ActivatedRoute,
    private joinSvc: JoinRequestService
  ) {
    this.tableId = Number(this.route.snapshot.paramMap.get('id'));
    this.loadPending();
  }

  // 待審清單
  loadPending() {
    this.loading = true;
    this.joinSvc.listPending(this.tableId).subscribe((list) => {
      this.requests = list;
      this.loading = false;
    });
  }
  // 房主決定
  onDecide(req: JoinRequestView, approve: boolean) {
    const dto: JoinRequestDecision = {
      requestId: req.id,
      approve,
    };
    this.joinSvc.decide(this.tableId, dto).subscribe(() => {
      this.loadPending();
    });
  }
}
