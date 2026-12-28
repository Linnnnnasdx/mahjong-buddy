import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { TableListDto } from '../table-list-dto.model';
import { TableService } from '../table/table.service';

@Component({
  selector: 'app-joined-tables-page',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './joined-tables-page.component.html',
  styleUrl: './joined-tables-page.component.css',
})
export class JoinedTablesPageComponent {
  tables: TableListDto[] = [];
  loading = true;

  constructor(private svc: TableService) {}

  ngOnInit() {
    this.svc.listJoined().subscribe((res) => {
      this.tables = res;
      this.loading = false;
    });
  }
}
