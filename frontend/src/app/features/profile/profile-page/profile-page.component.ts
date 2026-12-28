import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthTokenService } from '../../../core/auth-token.service';
import { ChangePasswordDto, UserProfileDto } from '../profile.model';
import { ProfileService } from '../profile.service';

@Component({
  selector: 'app-profile-page',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './profile-page.component.html',
  styleUrl: './profile-page.component.css',
})
export class ProfilePageComponent implements OnInit {
  form = this.fb.group({
    nickname: ['', [Validators.required, Validators.maxLength(20)]],
    contact: ['', [Validators.pattern('^[0-9]{10}$')]],
    introduce: ['', [Validators.maxLength(300)]],
  });

  loading = true;
  isEdit = false;
  errMsg = '';

  constructor(
    private fb: FormBuilder,
    private svc: ProfileService,
    private tokSvc: AuthTokenService,
    private router: Router
  ) {}
  ngOnInit(): void {
    this.errMsg = '';
    this.svc.get().subscribe({
      next: (p) => {
        this.form.patchValue(p);
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      },
    });
  }
  onEdit() {
    this.isEdit = true;
  }
  onCancel() {
    this.isEdit = false;
    this.svc.get().subscribe((p) => this.form.patchValue(p));
  }
  onSubmit() {
    this.errMsg = '';
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    const dto = this.form.value as UserProfileDto;
    this.svc.update(dto).subscribe({
      next: (r) => {
        this.tokSvc.updateNavNickname(r.nickname);
        this.isEdit = false;
        alert('個人資料已更新');
      },
      error: (e) => {
        switch (e.error) {
          case '暱稱已被使用':
            this.errMsg = '暱稱已被使用';
            break;
          default:
            this.errMsg = '更新失敗，請輸入正確的手機號碼格式';
        }
      },
    });
  }
  goVerify(){
    this.router.navigate(['/me/password/verify'])
  }
}
