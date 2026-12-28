import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import {
  FormBuilder,
  FormsModule,
  NgForm,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
import { Router, RouterLink, RouterModule } from '@angular/router';
import { TableListDto } from '../table-list-dto.model';
import { TableRequestDto } from '../table-request-dto.model';
import { TableService } from '../table/table.service';

@Component({
  selector: 'app-my-tables-page',
  standalone: true,
  imports: [CommonModule, FormsModule, ReactiveFormsModule, RouterModule],
  templateUrl: './my-tables-page.component.html',
  styleUrl: './my-tables-page.component.css',
})
export class MyTablesPageComponent implements OnInit {
  tables: TableListDto[] = [];
  loading = false;
  errMsg = '';
  sucMsg = '';
  // 控制「新增/編輯」表單
  form = this.fb.group({
    title: ['', [Validators.required]],
    address: ['', [Validators.required]],
    startTime: ['', [Validators.required]],
    ruleNote: ['', [Validators.required]],
  });
  isEdit = false; // false => 新增，true => 編輯
  editId!: number; // 編輯時的 table id
  constructor(
    private svc: TableService,
    private fb: FormBuilder,
    private router: Router
  ) {}
  ngOnInit(): void {
    this.reload();
  }
  // 載入列表
  reload(): void {
    this.loading = true;
    this.svc.listMine().subscribe((list) => {
      this.tables = list;
      this.loading = false;
    });
  }
  // 點「新增牌桌」按鈕
  onNew(): void {
    this.isEdit = false;
    this.form.reset();
  }
  // 點「編輯」按鈕 
  onEdit(t: TableListDto): void {
    this.isEdit = true;
    this.editId = t.id;
    this.form.patchValue({
      title: t.title,
      address: t.address,
      startTime: t.startTime,
      ruleNote: '',
    });
  }
  // 提交表單(新增或更新)
  onSubmit(): void {
    this.errMsg = '';
    this.sucMsg = '';
    const req: TableRequestDto = this.form.value as TableRequestDto;
    const obs = this.isEdit
      ? this.svc.update(this.editId, req)
      : this.svc.create(req);
    obs.subscribe({
      next: (_) => {
        console.log('提交成功');
        this.sucMsg = '提交成功👌';
        this.reload();
        this.onNew();
      },
      error: (e) => {
        console.log('提交失敗');
        this.errMsg = '提交失敗，欄位不得為空😰';
      },
    });
  }
  // 刪除
  onDelete(id: number): void {
    if (!confirm('確定要刪除此牌桌？')) return;
    this.svc.delete(id).subscribe({
      next: (_) => this.reload(),
      error: (e) => console.log('刪除失敗')
    });
  }

  // 跳轉到審核
  goRequestPage(tableId: number) {
    this.router.navigate(['/tables', tableId, 'requests']);
  }
}
