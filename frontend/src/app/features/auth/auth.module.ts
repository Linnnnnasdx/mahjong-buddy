import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { AuthRoutingModule } from './auth-routing.module';
import { ReactiveFormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { routes } from '../../app.routes';

@NgModule({
  declarations: [],
  imports: [
    CommonModule,
    AuthRoutingModule,
    ReactiveFormsModule,
    RouterModule.forChild(routes),
  ],
  providers: [AuthModule],
})
export class AuthModule {}

export interface RegisterRequest {
  username: string;
  password: string;
  nickname: string;
}
export interface LoginRequest {
  username: string;
  password: string;
}
export interface JwtResponse {
  accessToken: string;
  tokenType: string;
  userId: number;
  nickname: string;
}
