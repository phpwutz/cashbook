BEGIN;
INSERT INTO public.currency (id, divisor, iso4217_name)
VALUES (nextval('currency_seq'), 100, 'EUR');
INSERT INTO public.currency (id, divisor, iso4217_name)
VALUES (nextval('currency_seq'), 100, 'USD');

UPDATE cashbook SET currency_id = (select id FROM currency WHERE iso4217_name = 'EUR');
COMMIT;