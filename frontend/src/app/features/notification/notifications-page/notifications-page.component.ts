import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Router, RouterModule } from '@angular/router';
import { NotificationService } from '../notification.service';
import { Notification } from '../notification.model';

@Component({
  selector: 'app-notifications-page',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './notifications-page.component.html',
  styleUrl: './notifications-page.component.css',
})
export class NotificationsPageComponent implements OnInit {
  list: Notification[] = [];
  loading = true;
  constructor(private svc: NotificationService, private router: Router) {}
  ngOnInit(): void {
    this.reload();
  }
  reload() {
    this.loading = true;
    this.svc.listAll().subscribe({
      next: (n) => {
        this.list = n;
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }
  onListNotification(n: Notification) {
    if (!n.isRead) {
      this.svc.markRead(n.id).subscribe(() => (n.isRead = true));
    }
    if (n.type === 'REQUEST_SUBMITTED' && n.referenceTableId) {
      this.router.navigate(['tables', n.referenceTableId, 'requests']);
    } else if (n.referenceTableId) {
      this.router.navigate(['tables', n.referenceTableId]);
    }
  }
}
