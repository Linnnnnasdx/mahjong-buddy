import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';
import { shareReplay, switchMap, timer } from 'rxjs';
import { AuthTokenService } from './core/auth-token.service';
import { CoreModule } from './core/core.module';
import { AuthService } from './features/auth/auth.service';
import { NotificationService } from './features/notification/notification.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, CoreModule, CommonModule, RouterLink],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css',
})
export class AppComponent {
  constructor(
    private tok: AuthTokenService,
    private auth: AuthService,
    private notificationssvc: NotificationService
  ) {}
  isLoggedIn() {
    return !!this.tok.getToken();
  }
  logout() {
    this.auth.logout().subscribe();
  }

  unread$ = this.notificationssvc.unread$;
  nickname$ = this.tok.watchNickname();
}
