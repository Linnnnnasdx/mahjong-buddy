import { inject } from '@angular/core';
import { Router, CanActivateFn } from '@angular/router';
import { AuthTokenService } from './auth-token.service';

export const authGuard: CanActivateFn = () => {
  const tok = inject(AuthTokenService);
  const router = inject(Router);
  if (tok.getToken()) {
    return true; // 已登入 -> 放行
  }
  return router.createUrlTree(['/auth/login']);
};
