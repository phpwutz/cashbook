import { HttpClient } from '@angular/common/http';
import { Inject, Injectable } from '@angular/core';
import { Cashbook } from './cashbook-overview/cashbook';

@Injectable({
    providedIn: 'root',
})
export class CashbookStore {
    constructor(
        @Inject(HttpClient) protected http: HttpClient,
    ) {}

    getCashbook(id: number) {
        this.http.get<Cashbook[]>('/api/cashbooks/' + id)
    }

    listCashbooks() {
        this.http.get<Cashbook[]>('/api/cashbooks/list')
    }
}
