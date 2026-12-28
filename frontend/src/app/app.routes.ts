import { Routes } from '@angular/router';
import { authGuard } from './core/auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: '/tables', pathMatch: 'full' },
  {
    path: 'auth',
    loadChildren: () =>
      import('./features/auth/auth.module').then((m) => m.AuthModule),
  },
  {
    path: 'tables',
    canActivate: [authGuard],
    loadChildren: () =>
      import('./features/table/table.module').then((m) => m.TableModule),
  },
  {
    path: 'notifications',
    canActivate: [authGuard],
    loadComponent: () =>
      import(
        './features/notification/notifications-page/notifications-page.component'
      ).then((m) => m.NotificationsPageComponent),
  },
  {
    path: 'me',
    canActivate: [authGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        loadComponent: () =>
          import('./features/profile/profile-page/profile-page.component').then(
            (m) => m.ProfilePageComponent
          ),
      },
      {
        path: 'password',
        children: [
          {
            path: 'verify',
            loadComponent: () =>
              import(
                './features/profile/verify-contact/verify-contact.component'
              ).then((m) => m.VerifyContactComponent),
          },
          {
            path: 'new',
            loadComponent: () =>
              import(
                './features/profile/new-password/new-password.component'
              ).then((m) => m.NewPasswordComponent),
          },
        ],
      }
    ],
  },
  {
    path: 'offline',
    loadComponent: () =>
      import('./features/no-response-page/no-response-page.component').then(
        (m) => m.NoResponsePageComponent
      ),
  },
];
