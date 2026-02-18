import { ResolveFn } from '@angular/router';
import { inject } from '@angular/core';
import { Cashbook } from './cashbook-overview/cashbook';
import { HttpClient } from '@angular/common/http';

export const cashbookResolver: ResolveFn<Cashbook> = (route) => {
    const http = inject(HttpClient);
    const id = route.paramMap.get('id');

    return http.get<Cashbook>(`/api/cashbooks/${id}`);
};
