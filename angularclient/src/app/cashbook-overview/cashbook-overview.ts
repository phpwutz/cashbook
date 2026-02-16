import { HttpClient } from '@angular/common/http';
import { Component, Inject, signal } from '@angular/core';
import { Cashbook, CreateCashbookDto } from './cashbook';
import { FormsModule } from '@angular/forms';
import { AsyncPipe, JsonPipe } from '@angular/common';
import { Observable, startWith, Subject, switchMap } from 'rxjs';

@Component({
    selector: 'app-cashbook-overview',
    imports: [FormsModule, JsonPipe],
    templateUrl: './cashbook-overview.html',
    styleUrl: './cashbook-overview.css',
})
export class CashbookOverview {
    constructor(
        @Inject(HttpClient) protected http: HttpClient,
    ) {}
	
    cashbooks = signal<Cashbook[]>([]);
    model = new CreateCashbookDto("");
    submitted = false;

    loadCashbooks() {
        this.http.get<Cashbook[]>('/api/cashbooks/list')
            .subscribe(data => this.cashbooks.set(data));
    }

    ngOnInit() {
        this.loadCashbooks();
    }

    onSubmit() {
        this.http.post('/api/cashbooks/add', this.model)
            .subscribe(() => this.loadCashbooks());
    }
}
