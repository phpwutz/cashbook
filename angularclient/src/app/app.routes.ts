import {Routes} from '@angular/router';
import {CashbookOverview} from './cashbook-overview/cashbook-overview';
import {CashbookDetail} from './cashbook-detail/cashbook-detail';
import {cashbookResolver} from './cashbook-resolver';
import {currencyResolver} from './currency-resolver';

export const routes: Routes = [
  {
    path: "cashbooks/:id",
    component: CashbookDetail,
    resolve: {
      cashbook: cashbookResolver,
    }
  },
  {
    path: "cashbooks",
    component: CashbookOverview,
    resolve: {
      currencies: currencyResolver,
    }
  },
];
