import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { AuthTokenService } from '../../../core/auth-token.service';
import { RegisterRequest } from '../auth.module';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule,ReactiveFormsModule,RouterModule],
  templateUrl: './register.page.html',
  styleUrl: './register.page.css'
})
export class RegisterPageComponent implements OnInit {
  form = this.fb.group({
    username: ['', [Validators.required, Validators.pattern(/^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d]{6,20}$/)]],
    password: ['', [Validators.required, Validators.pattern(/^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d]{6,20}$/)]],
    nickname: ['', [Validators.required]]
  });
  errMsg = '';
  constructor(
    private fb: FormBuilder,
    private auth: AuthService,
    private tok: AuthTokenService,
    private router: Router
  ) {}
  ngOnInit(): void {
    // 已登入者直接轉首頁
    if (this.tok.getToken()) {
      this.router.navigateByUrl('/tables');
    }
  }
  submit(): void {
    this.errMsg = '';
    if (this.form.invalid) return;
    const req = this.form.value as RegisterRequest;
    this.auth.register(req).subscribe({
      // 後端註冊即回 token => 直接進入 /tables
      next: _ => this.router.navigateByUrl('/tables'),
      error: (e) => {
        switch (e.error){
          case 'username is existing!':
          this.errMsg = '帳號已存在';
          break;

          case 'nickname is existing':
          this.errMsg = '暱稱已存在';
          break;

          default:
            this.errMsg = "註冊失敗"
        }
        console.log(this.errMsg);
      }
    });
  }
 }
