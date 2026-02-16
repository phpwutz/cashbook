import { RedirectCommand, ResolveFn, Router } from '@angular/router';
import { CashbookStore } from './cashbook-store';
import { inject } from '@angular/core';
import { catchError, of } from 'rxjs';
import { Cashbook } from './cashbook-overview/cashbook';
import { HttpClient } from '@angular/common/http';

export const cashbookResolver: ResolveFn<Cashbook> = (route) => {
    const http = inject(HttpClient);
    const id = route.paramMap.get('id');

    return http.get<Cashbook>(`/api/cashbooks/${id}`);
};
