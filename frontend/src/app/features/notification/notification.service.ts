import { HttpClient } from '@angular/common/http';
import { Injectable, OnInit } from '@angular/core';
import { BehaviorSubject, map, Observable, tap, timer } from 'rxjs';
import { Notification } from './notification.model';

@Injectable({ providedIn: 'root' })
export class NotificationService{
  private base = 'http://localhost:8080/api/notifications';

  private unreadCount$ = new BehaviorSubject<number>(0);
  readonly unread$ = this.unreadCount$.asObservable();
  constructor(private http: HttpClient) {
    // 刷新通知 30s
    timer(0, 30000).subscribe(() => this.reload());
  }

  // 取得目前登入者所有通知，createdAt DESC
  listAll() {
    return this.http.get<Notification[]>(this.base);
  }
  // 將通知標記為已讀
  markRead(id: number): Observable<void> {
    return this.http
      .patch<void>(`${this.base}/${id}/read`, {})
      .pipe(
        map(() =>
          this.unreadCount$.next(Math.max(0, this.unreadCount$.value - 1))
        )
      );
  }
  reload() {
    return this.http
      .get<Notification[]>(this.base)
      .pipe(map((list) => list.filter((n) => !n.isRead).length))
      .subscribe((c) => {
        console.log('未讀:',c);
        this.unreadCount$.next(c);
      });
  }
}
