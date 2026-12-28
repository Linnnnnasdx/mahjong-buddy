import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { catchError, Observable, of, tap } from 'rxjs';
import { AuthTokenService } from '../../core/auth-token.service';
import { JwtResponse, LoginRequest, RegisterRequest } from './auth.module';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly base = 'http://localhost:8080/api/users';
  constructor(
    private http: HttpClient,
    private tok: AuthTokenService,
    private router: Router
  ) {}
  login(req: LoginRequest) {
    return this.http
      .post<JwtResponse>(`${this.base}/login`, req)
      .pipe(tap((res) => this.tok.set(res.accessToken,res.nickname)));
  }
  register(req: RegisterRequest) {
    return this.http
      .post<JwtResponse>(`${this.base}/register`, req)
      .pipe(tap((res) => this.tok.set(res.accessToken,res.nickname)));
  }

  logout():Observable<void>{
    return this.http.post<void>(`${this.base}/logout`,null).pipe(
      tap(() =>{
        this.tok.clear();
        this.router.navigateByUrl('/auth/login');
      }),
      catchError(err => {
        this.tok.clear();
        return of(void 0);
      })
    );
  }
}
