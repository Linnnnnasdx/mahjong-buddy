import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable, OnInit } from '@angular/core';
import { Observable } from 'rxjs';
import { TableDetailDto } from '../table-detail-dto.model';
import { TableListDto } from '../table-list-dto.model';
import { TableRequestDto } from '../table-request-dto.model';

@Injectable({ providedIn: 'root' })
export class TableService {
  private readonly base = 'http://localhost:8080/api/tables';
  constructor(private http: HttpClient) {}
  // 取得開放中牌桌
  listOpen(): Observable<TableListDto[]> {
    return this.http.get<TableListDto[]>(this.base);
  }
  // 關鍵字＋日期搜尋
  search(kw = '', date = ''): Observable<TableListDto[]> {
    let params = new HttpParams();
    if (kw) params = params.set('kw', kw);
    if (date) params = params.set('date', date); // yyyy-mm-dd
    return this.http.get<TableListDto[]>(`${this.base}/search`, { params });
  }
  // 細節
  detail(id: number): Observable<TableDetailDto> {
    return this.http.get<TableDetailDto>(`${this.base}/${id}`);
  }
  // 取得我建立的房間
  listMine(): Observable<TableListDto[]> {
    return this.http.get<TableListDto[]>(`${this.base}/mine`);
  }
  // 取得已加入的房間
  listJoined(): Observable<TableListDto[]> {
    return this.http.get<TableListDto[]>(`${this.base}/joined`);
  }
  // 新增
  create(req: TableRequestDto): Observable<TableListDto> {
    return this.http.post<TableListDto>(this.base, req);
  }
  // 修改
  update(id: number, req: TableRequestDto): Observable<TableListDto> {
    return this.http.patch<TableListDto>(`${this.base}/${id}`, req);
  }
  // 刪除
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.base}/${id}`);
  }
  // 退出房間
  quit(id: number) {
    return this.http.post<void>(`${this.base}/${id}/quit`, null);
  }
}
