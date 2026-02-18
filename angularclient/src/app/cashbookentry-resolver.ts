import {inject} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {CashbookEntry} from './cashbook-entry-form/cashbook-entry';
import {ResolveFn} from '@angular/router';

export const cashbookEntryResolver: ResolveFn<CashbookEntry> = (route) => {
  const http = inject(HttpClient);
  const id = route.paramMap.get('id');

  return http.get<CashbookEntry>(`/api/cashbooks/${id}/entries`);
};
