export enum UserRole {
  ARTIST = 'ARTIST',
  RIGHTS_HOLDER = 'RIGHTS_HOLDER',
  ORGANIZER = 'ORGANIZER',
  ADMIN = 'ADMIN',
  LEGAL = 'LEGAL'
}

export interface User {
  id: number;
  email: string;
  name: string;
  role: UserRole;
}

export interface LoginRequest {
  email: string;
  password: string;
}

export interface RegisterRequest {
  name: string;
  email: string;
  password: string;
  role: UserRole;
  stageName?: string;
}

export interface AuthResponse {
  token: string;
  email: string;
  name: string;
  role: UserRole;
  userId: number;
}
