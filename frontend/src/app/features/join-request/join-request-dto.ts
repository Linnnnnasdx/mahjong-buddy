export interface JoinRequestView {
  id: number;
  userId: number;
  userNickname: string;
  requestedAt: string;
}

export interface JoinRequestDecision {
  requestId: number;
  approve: boolean;
}
