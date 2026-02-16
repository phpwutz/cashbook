import { Routes } from '@angular/router';
import { CashbooksModule } from './cashbooks/cashbooks-module';
import { CashbookOverview } from './cashbook-overview/cashbook-overview';

export const routes: Routes = [
    {
        path: "cashbooks",
        component: CashbookOverview
    },
    {
        path: "cashbooks/:id",
        component: CashbookOverview
    }
];
