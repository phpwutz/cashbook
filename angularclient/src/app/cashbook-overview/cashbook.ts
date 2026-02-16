
export type Cashbook = {
    id: number,
    name: string
}


export class CreateCashbookDto {
    constructor(
        public name: string
    ){}
}