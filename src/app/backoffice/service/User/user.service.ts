// src/app/backoffice/user/user.service.ts
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { User } from '../../models/user.model';


@Injectable({ providedIn: 'root' })
export class UserService {
  private apiUrl = 'http://localhost:8089api/users'; // Adjust as needed

  constructor(private http: HttpClient) {}

  getUsers(): Observable<User[]> {
    return this.http.get<User[]>(this.apiUrl);
  }
}