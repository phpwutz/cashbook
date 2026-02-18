import { Component, inject } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { ActivatedRoute } from '@angular/router';
import { map } from 'rxjs';
import { CashbookEntryForm } from '../cashbook-entry-form/cashbook-entry-form';
import {DatePickerModule} from 'primeng/datepicker';
import {TableModule} from 'primeng/table';

@Component({
  selector: 'app-cashbook-detail',
  imports: [CashbookEntryForm, DatePickerModule, TableModule],
  templateUrl: './cashbook-detail.html',
  styleUrl: './cashbook-detail.css',
})
export class CashbookDetail {
	private route = inject(ActivatedRoute);

	protected cashbook = toSignal(
	  this.route.data.pipe(map(d => d['cashbook']))
	);

	protected entries = toSignal(
	  this.route.data.pipe(map(d => d['entries']))
	);
}
