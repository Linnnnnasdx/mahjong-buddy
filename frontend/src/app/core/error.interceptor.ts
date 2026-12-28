import {
  HttpErrorResponse,
  HttpEvent,
  HttpHandler,
  HttpInterceptor,
  HttpRequest,
} from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { catchError, Observable, throwError } from 'rxjs';
import { AuthTokenService } from './auth-token.service';

@Injectable()
export class ErrorInterceptor implements HttpInterceptor {
  constructor(private router: Router, private tokSvc: AuthTokenService) {}
  intercept(
    req: HttpRequest<any>,
    next: HttpHandler
  ): Observable<HttpEvent<any>> {
    return next.handle(req).pipe(
      catchError((err: HttpErrorResponse) => {
        const isBackendDown =
          err.status === 0
        if (isBackendDown) {
          console.log('ERR:', err.status);
          this.tokSvc.clear();
          if (this.router.url !== '/offline') {
            this.router.navigate(['/offline']);
          }
        }
        return throwError(() => err);
      })
    );
  }
}
