import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { AuthTokenService } from '../../../core/auth-token.service';
import { LoginRequest } from '../auth.module';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule,ReactiveFormsModule,RouterModule],
  templateUrl: './login.page.html',
  styleUrl: './login.page.css'
})
export class LoginPageComponent implements OnInit {
  form = this.fb.group({
    username: ['', [Validators.required, Validators.minLength(6)]],
    password: ['', [Validators.required, Validators.minLength(6)]]
  });
  errMsg = '';
  constructor(
    private fb: FormBuilder,
    private auth: AuthService,
    private tok: AuthTokenService,
    private router: Router
  ) {}
  ngOnInit(): void {
    // 若已登入則直接跳至 /tables
    if (this.tok.getToken()) {
      this.router.navigateByUrl('/tables');
    }
  }
  submit(): void {
    if (this.form.invalid) return;
    const req = this.form.value as LoginRequest;
    this.auth.login(req).subscribe({
      next: _ => this.router.navigateByUrl('/tables'),
      error: e => {
        this.errMsg = '登入失敗';
      }
    });
  }
 }
