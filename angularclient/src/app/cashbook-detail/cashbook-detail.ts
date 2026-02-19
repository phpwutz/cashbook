import {Component, computed, Inject, inject, signal} from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { ActivatedRoute } from '@angular/router';
import {map, merge, Subject, switchMap} from 'rxjs';
import { CashbookEntryForm } from '../cashbook-entry-form/cashbook-entry-form';
import {DatePickerModule} from 'primeng/datepicker';
import {TableModule} from 'primeng/table';
import {CashbookEntry} from '../cashbook-entry-form/cashbook-entry';
import {HttpClient} from '@angular/common/http';
import {InputNumberModule} from 'primeng/inputnumber';
import {CurrencyPipe} from '@angular/common';

@Component({
  selector: 'app-cashbook-detail',
  imports: [CurrencyPipe, CashbookEntryForm, DatePickerModule, TableModule, InputNumberModule],
  templateUrl: './cashbook-detail.html',
  styleUrl: './cashbook-detail.css',
})
export class CashbookDetail {
  constructor(
    @Inject(HttpClient) protected http: HttpClient,
  ) {
  }

  ngOnInit() {
    this.reloadEntries();
  }
	private route = inject(ActivatedRoute);

	protected cashbook = toSignal(
	  this.route.data.pipe(map(d => d['cashbook']))
	);
  private reload$ = new Subject<void>();
  protected entries = toSignal(
    merge(
      // this.route.data.pipe(map(d => d['entries'])),  // initial load
      this.reload$.pipe(
        switchMap(() =>
          this.http.get<CashbookEntry[]>(
            `/api/cashbooks/${this.cashbook()?.id}/entries`
          )
        )
      )
    ),
    { initialValue: [] }
  );
  reloadEntries= () =>{
    this.reload$.next();
  }
  protected totalAmountIn = computed(() =>
    this.entries().reduce((sum, entry) => sum + (entry.amountIn ?? 0), 0)
  );
  protected totalAmountOut = computed(() =>
    this.entries().reduce((sum, entry) => sum + (entry.amountOut ?? 0), 0)
  );
}
