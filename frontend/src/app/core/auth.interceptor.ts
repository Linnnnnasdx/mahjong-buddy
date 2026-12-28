import { HttpHandler, HttpInterceptor, HttpInterceptorFn, HttpRequest } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { AuthTokenService } from './auth-token.service';

@Injectable()
export class AuthInterceptor implements HttpInterceptor {
  constructor(private tok: AuthTokenService) {}
  intercept(req: HttpRequest<any>, next: HttpHandler) {
    const t = this.tok.getToken();
    return next.handle(
      t ? req.clone({ setHeaders: { Authorization: `Bearer ${t}` } }) : req
    );
  }
}
