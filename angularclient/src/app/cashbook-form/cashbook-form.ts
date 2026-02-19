import {Component, EventEmitter, inject, Inject, Output, Signal} from '@angular/core';
import {CreateCashbookDto} from '../cashbook-overview/cashbook';
import {HttpClient} from '@angular/common/http';
import {CreateCashbookEntry} from '../cashbook-entry-form/cashbook-entry';
import {toSignal} from '@angular/core/rxjs-interop';
import {map} from 'rxjs';
import {ActivatedRoute} from '@angular/router';
import {Currency} from '../apitypes/Currency';
import {FormsModule, ReactiveFormsModule} from '@angular/forms';
import {JsonPipe} from '@angular/common';
import {SelectModule} from 'primeng/select';
import {InputText} from 'primeng/inputtext';
import {Button} from 'primeng/button';

@Component({
  selector: 'app-cashbook-form',
  imports: [
    FormsModule,
    JsonPipe,
    ReactiveFormsModule,
    SelectModule,
    InputText,
    Button
  ],
  templateUrl: './cashbook-form.html',
  styleUrl: './cashbook-form.css',
})
export class CashbookForm {

  private route = inject(ActivatedRoute);
  protected currencies : Signal<Currency[]>= toSignal(
    this.route.data.pipe(map(d => d['currencies']))
  );
  model = new CreateCashbookDto("", this.currencies()[0]?.id);
  @Output() cashbookCreated = new EventEmitter<CreateCashbookDto>();
  constructor(
    @Inject(HttpClient) protected http: HttpClient,
  ) {
  }

  onSubmit() {
    console.log('submit', this.model);
    this.http.post('/api/cashbooks/add', this.model)
      .subscribe(() => {
        console.log('saved');
        this.cashbookCreated.emit(this.model);
      });
  }
}
