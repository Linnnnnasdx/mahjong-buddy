import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { NotificationService } from '../../notification/notification.service';
import { TableListDto } from '../table-list-dto.model';
import { TableService } from '../table/table.service';

@Component({
  standalone: true,
  selector: 'app-table-list-page',
  styleUrls: ['./list-page.component.css'],
  templateUrl: './list-page.component.html',
  imports: [CommonModule, FormsModule, RouterLink],
})
export class ListPageComponent {
  kw = '';
  date = '';
  tables: TableListDto[] = [];
  loading = false;
  constructor(private svc: TableService,private notifSvc:NotificationService) {}
  ngOnInit() {
    this.loadOpen();
    this.notifSvc.reload();
  }
  // 讀取開放中
  loadOpen() {
    this.loading = true;
    this.svc.listOpen().subscribe((res) => {
      this.tables = res;
      this.loading = false;
    });
  }
  // 搜尋
  search() {
    this.loading = true;
    this.svc.search(this.kw.trim(), this.date).subscribe((res) => {
      this.tables = res;
      this.loading = false;
    });
  }
  clear() {
    this.kw = '';
    this.date = '';
    this.loadOpen();
  }
}
