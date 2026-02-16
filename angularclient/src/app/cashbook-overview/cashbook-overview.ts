import { HttpClient } from '@angular/common/http';
import { Component, Inject } from '@angular/core';

@Component({
    selector: 'app-cashbook-overview',
    imports: [],
    templateUrl: './cashbook-overview.html',
    styleUrl: './cashbook-overview.css',
})
export class CashbookOverview {
    //private http = inject(HttpClient);
    constructor(@Inject(HttpClient) protected http: HttpClient) {}


    ngOnInit(): void {
        console.log('ngoninit');
        this.http.get('/api/cashbooks/list').subscribe(console.log);
    }
}
