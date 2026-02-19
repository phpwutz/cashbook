import {Component, EventEmitter, inject, Inject, Input, Output, signal, ViewChild} from '@angular/core';
import {HttpClient} from '@angular/common/http';

import {CreateCashbookEntry} from './cashbook-entry';
import {FormsModule, NgForm} from '@angular/forms';
import {DatePickerModule} from 'primeng/datepicker';
import {FloatLabelModule} from 'primeng/floatlabel';
import {InputTextModule} from 'primeng/inputtext';
import {CardModule} from 'primeng/card';
import {InputNumberModule} from 'primeng/inputnumber';
import {FluidModule} from 'primeng/fluid';
import {ButtonModule} from 'primeng/button';
import {toSignal} from '@angular/core/rxjs-interop';
import {map} from 'rxjs';
import {ActivatedRoute} from '@angular/router';

enum ViewMode {
  Month = "month",
  Year = "year",
}


@Component({
  selector: 'app-cashbook-entry-form',
  imports: [
    FormsModule,
    FloatLabelModule,
    InputTextModule,
    InputNumberModule,
    ButtonModule,
    DatePickerModule,
    FluidModule,
    CardModule
  ],
  templateUrl: './cashbook-entry-form.html',
  styleUrl: './cashbook-entry-form.css',
})
export class CashbookEntryForm {
  model!: CreateCashbookEntry;
  @Output() entryCreated = new EventEmitter<CreateCashbookEntry>();
  @Input({required: true}) cashbook_id!: string;
  @Input({required: true}) currency_divisor!: number;
  @ViewChild('cashbookentryForm') form!: NgForm;


  constructor(
    @Inject(HttpClient) protected http: HttpClient,
  ) {
    this.model = new CreateCashbookEntry(new Date(), "", 0, 0);
  }


  onSubmit() {
    console.log('submit', this.model);
    console.log(this.currency_divisor);
    this.http.post('/api/cashbooks/' + parseInt(this.cashbook_id) + '/add_entry', {
      ...this.model,
      caldate: null,
      amountIn: this.model.amountIn * this.currency_divisor,
      amountOut: this.model.amountOut * this.currency_divisor,
      calday: this.model.caldate.getDate(),
      calmonth: this.model.caldate.getMonth() + 1,
      calyear: this.model.caldate.getFullYear(),
      cashbook_id: this.cashbook_id
    })
      .subscribe({
        next: () => {
          console.log('saved');
          this.entryCreated.emit(this.model);
        },
        error: err => {
          if (Array.isArray(err.error)) {
            err.error.forEach((e: any) => {
              const control = this.form.controls[e.field];
              if (control) {
                control.setErrors({
                  ...control.errors,
                  backend: e.defaultMessage
                });
              }
            });
          }
        }
      });
  }
}
