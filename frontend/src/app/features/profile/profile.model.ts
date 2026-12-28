export interface UserProfileDto{
    nickname:string;
    contact:string | null;
    intorduce:string | null;
}

export interface ChangePasswordDto{
    contact:string;
    newPassword:string;
}