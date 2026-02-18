export type CashbookEntry = {
  cashbook_id: number;
  calyear: number;
  calmonth: number;
  calday: number;
  description: string;
  amountIn: number;
  amountOut: number;
}

export class CreateCashbookEntry {
  constructor(
    public caldate: Date,
    public description: string,
    public amountIn: number,
    public amountOut: number,
  ) {

  }
}
