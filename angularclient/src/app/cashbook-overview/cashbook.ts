export type Cashbook = {
  id: number,
  name: string,
  currency_id: number,
  currency_code: string,
  currency_divisor: number,
}


export class CreateCashbookDto {
  constructor(
    public name: string,
    public currency_id: number,
  ) {
  }
}
