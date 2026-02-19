import {HttpClient} from '@angular/common/http';
import {Component, Inject, signal} from '@angular/core';
import {Cashbook} from './cashbook';
import {FormsModule} from '@angular/forms';
import {CashbookForm} from '../cashbook-form/cashbook-form';
import {CurrencyPipe} from '@angular/common';
import {TableModule} from 'primeng/table';

@Component({
  selector: 'app-cashbook-overview',
  imports: [FormsModule, CashbookForm, CurrencyPipe, TableModule],
  templateUrl: './cashbook-overview.html',
  styleUrl: './cashbook-overview.css',
})
export class CashbookOverview {
  constructor(
    @Inject(HttpClient) protected http: HttpClient,
  ) {
  }

  cashbooks = signal<Cashbook[]>([]);

  loadCashbooks() {
    this.http.get<Cashbook[]>('/api/cashbooks/list')
      .subscribe(data => this.cashbooks.set(data));
  }

  ngOnInit() {
    this.loadCashbooks();
  }

}
