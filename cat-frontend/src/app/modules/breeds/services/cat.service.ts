import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class CatService {
  private apiUrl = environment.apiUrl + '/breeds';

  constructor(private http: HttpClient) {}

  getBreeds(limit: number = 10, page: number = 0): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}?limit=${limit}&page=${page}`);
  }

  getAllBreeds(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/all`);
  }

  getBreedById(id: string): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/${id}`);
  }

  searchBreeds(query: string): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/search?query=${query}`);
  }

  getImagesByBreedId(breedId: string): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/imagesbybreedid?breed_id=${breedId}`);
  }
}
