import { Routes } from '@angular/router';
import { CashbooksModule } from './cashbooks/cashbooks-module';
import { CashbookOverview } from './cashbook-overview/cashbook-overview';
import { CashbookDetail } from './cashbook-detail/cashbook-detail';
import { cashbookResolver } from './cashbook-resolver';

export const routes: Routes = [
    {
        path: "cashbooks/:id",
        component: CashbookDetail,
		resolve: {
		   cashbook: cashbookResolver,
		   //entries: cashbookEntriesResolver
		 }
    },
    {
        path: "cashbooks",
        component: CashbookOverview
    },
];
