export interface Notification {
  id: number;
  type: 'REQUEST_SUBMITTED' | 'REQUEST_APPROVED' | 'REQUEST_REJECTED';
  referenceId: number;
  referenceTableId: number;
  message: string;
  isRead: boolean;
  createdAt: string;
}
