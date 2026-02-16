import { Component, signal, inject } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { PLATFORM_ID, APP_ID, Inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('angularclient');

  //private http = inject(HttpClient);
  constructor(@Inject(HttpClient) protected http: HttpClient) {}

  
  ngOnInit(): void {
	console.log('ngoninit');
	//this.http.get('/api/hello').subscribe(console.log);
  }
}
