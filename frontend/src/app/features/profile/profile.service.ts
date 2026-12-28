import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { ChangePasswordDto, UserProfileDto } from './profile.model';

@Injectable({ providedIn: 'root' })
export class ProfileService {
  private base = 'http://localhost:8080/api/users/me';
  constructor(private http: HttpClient) {}
  get() {
    return this.http.get<UserProfileDto>(this.base);
  }

  update(dto: UserProfileDto) {
    return this.http.patch<UserProfileDto>(this.base, dto);
  }
  changePassword(contact: string, newPw: string) {
    return this.http.patch(
      `${this.base}/password`,
      {
        contact,
        newPassword: newPw,
      },
      { responseType: 'text' as 'json' }
    );
  }
}
