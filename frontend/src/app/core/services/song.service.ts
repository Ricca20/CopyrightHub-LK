import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Song, SongRequest, SongRight, SongRightRequest } from '../models/song.model';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class SongService {
  private apiUrl = `${environment.apiUrl}/songs`;

  constructor(private http: HttpClient) {}

  createSong(request: SongRequest): Observable<Song> {
    return this.http.post<Song>(this.apiUrl, request);
  }

  getAllSongs(): Observable<Song[]> {
    return this.http.get<Song[]>(this.apiUrl);
  }

  getApprovedSongs(): Observable<Song[]> {
    return this.http.get<Song[]>(`${this.apiUrl}/approved`);
  }

  getSongById(id: number): Observable<Song> {
    return this.http.get<Song>(`${this.apiUrl}/${id}`);
  }

  getSongsByArtist(artistId: number): Observable<Song[]> {
    return this.http.get<Song[]>(`${this.apiUrl}/artist/${artistId}`);
  }

  approveSong(id: number): Observable<Song> {
    return this.http.put<Song>(`${this.apiUrl}/${id}/approve`, {});
  }

  addSongRight(request: SongRightRequest): Observable<SongRight> {
    return this.http.post<SongRight>(`${this.apiUrl}/rights`, request);
  }

  getSongRights(songId: number): Observable<SongRight[]> {
    return this.http.get<SongRight[]>(`${this.apiUrl}/${songId}/rights`);
  }
}
