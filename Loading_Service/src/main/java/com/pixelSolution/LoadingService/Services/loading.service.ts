import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class LoadingService {

  // POINTING TO LOADING MICROSERVICE (Port 8082)
  private apiUrl = 'http://localhost:8082/api/loading';

  constructor(private http: HttpClient) { }

  createLoad(loadData: any): Observable<any> {
    return this.http.post(this.apiUrl, loadData);
  }
}