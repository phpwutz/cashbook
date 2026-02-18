import {Routes} from '@angular/router';
import {CashbookOverview} from './cashbook-overview/cashbook-overview';
import {CashbookDetail} from './cashbook-detail/cashbook-detail';
import {cashbookResolver} from './cashbook-resolver';
import {cashbookEntryResolver} from './cashbookentry-resolver';

export const routes: Routes = [
  {
    path: "cashbooks/:id",
    component: CashbookDetail,
    resolve: {
      cashbook: cashbookResolver,
      entries: cashbookEntryResolver
    }
  },
  {
    path: "cashbooks",
    component: CashbookOverview
  },
];
