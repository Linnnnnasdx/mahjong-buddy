import { Injectable } from '@angular/core';
import { BehaviorSubject, Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class AuthTokenService {
  private token$ = new BehaviorSubject<string | null>(this.readToken());
  private nickname$ = new BehaviorSubject<string | null>(this.readNickname());

  set(tok: string, nickname: string) {
    localStorage.setItem('accessToken', tok);
    localStorage.setItem('nickname', nickname);
    this.token$.next(tok);
    this.nickname$.next(nickname);
  }
  clear() {
    localStorage.removeItem('accessToken');
    localStorage.removeItem('nickname');
    this.token$.next(null);
    this.nickname$.next(null);
  }
  getToken() {
    return this.token$.value;
  }
  getNickname() {
    return this.nickname$.value;
  }
  watchToken(): Observable<string | null> {
    return this.token$.asObservable();
  }
  watchNickname(): Observable<string | null> {
    return this.nickname$.asObservable();
  }
  private readToken() {
    return localStorage.getItem('accessToken');
  }
  private readNickname() {
    return localStorage.getItem('nickname');
  }

  updateNavNickname(newNickname: string) {
    localStorage.setItem('nickname',newNickname);
    this.nickname$.next(newNickname);
  }
}
