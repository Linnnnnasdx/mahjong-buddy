import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { ChangePwState } from '../change-pw.state';
import { ProfileService } from '../profile.service';

@Component({
  selector: 'app-verify-contact',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './verify-contact.component.html',
  styleUrl: './verify-contact.component.css',
})
export class VerifyContactComponent {
  form = this.fb.group({
    contact: ['', Validators.required],
  });
  errmsg = '';
  loading = false;
  constructor(
    private fb: FormBuilder,
    private svc: ProfileService,
    private state: ChangePwState,
    private router: Router
  ) {}

  onSubmit() {
    this.errmsg = '';
    if (this.form.invalid) return;
    this.loading = true;
    const input = this.form.value.contact!.trim();
    this.svc.get().subscribe({
      next: (me) => {
        this.loading = false;
        if (input === (me.contact ?? '')) {
          this.state.contact = input;
          this.router.navigate(['/me/password/new']);
        } else {
          this.errmsg = '聯絡方式錯誤!';
        }
      },
      error: () => {
        this.loading = false;
        this.errmsg = '驗證失敗';
      },
    });
  }
}
