export interface TableListDto {
    id: number;
    title: string;
    address: string;
    startTime: string;
    currentMembers: number;
    status: 'OPEN' | 'FULL' | 'CLOSED';
   }