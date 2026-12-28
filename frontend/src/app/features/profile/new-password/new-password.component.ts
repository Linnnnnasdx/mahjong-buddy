import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthTokenService } from '../../../core/auth-token.service';
import { ChangePwState } from '../change-pw.state';
import { ProfileService } from '../profile.service';

@Component({
  selector: 'app-new-password',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './new-password.component.html',
  styleUrl: './new-password.component.css',
})
export class NewPasswordComponent implements OnInit {
  form = this.fb.group(
    {
      pw1: [
        '',
        [Validators.required, Validators.pattern(/^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d]{6,20}$/)],
      ],
      pw2: ['', Validators.required],
    },
    {
      validators: (fg) =>
        fg.value.pw1 === fg.value.pw2 ? null : { diff: true },
    }
  );
  errmsg = '';
  constructor(
    private fb: FormBuilder,
    private state: ChangePwState,
    private svc: ProfileService,
    private tokenSvc: AuthTokenService,
    private router: Router
  ) {}
  ngOnInit() {
    if (!this.state.contact) this.router.navigate(['/me/password/verify']);
  }
  submit() {
    this.errmsg = '';
    if (this.form.invalid) return;
    this.svc
      .changePassword(this.state.contact!, this.form.value.pw1!)
      .subscribe({
        next: () => {
          alert('密碼已更新，請重新登入');
          this.state.clear();
          this.tokenSvc.clear();
          this.router.navigate(['/auth/login']);
        },
        error: (e) => (this.errmsg = '更新失敗'),
      });
  }
}
