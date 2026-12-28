import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { JoinRequestDecision, JoinRequestView } from './join-request-dto';

@Injectable({ providedIn: 'root' })
export class JoinRequestService {
  private base = 'http://localhost:8080/api/tables';
  constructor(private http: HttpClient) {}
  // 送出申請
  request(tableId: number): Observable<number> {
    return this.http.post<number>(`${this.base}/${tableId}/requests`, null);
  }
  // 房主列出待審列表
  listPending(tableId: number): Observable<JoinRequestView[]> {
    return this.http.get<JoinRequestView[]>(`${this.base}/${tableId}/requests`);
  }
  // 房主接受/拒絕 (D)
  decide(tableId: number, dto: JoinRequestDecision): Observable<void> {
    return this.http.patch<void>(`${this.base}/${tableId}/requests`, dto);
  }
}
