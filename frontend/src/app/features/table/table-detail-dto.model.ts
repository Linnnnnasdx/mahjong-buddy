export interface TableDetailDto {
    id: number;
    title: string;
    address: string;
    startTime: string;        // ISO 字串
    currentMembers: number;
    ruleNote: string;
    ownerNickName: string;
    status: 'OPEN' | 'FULL' | 'CLOSED';
    role: 'OWNER' | 'MEMBER' | 'GUEST';
   }