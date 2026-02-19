import {ResolveFn} from '@angular/router';
import {inject} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Currency} from './apitypes/Currency';


export const currencyResolver: ResolveFn<Currency[]> = (route) => {
  const http = inject(HttpClient);
  return http.get<Currency[]>(`/api/currencies/list`);
};

