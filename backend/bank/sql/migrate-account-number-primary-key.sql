BEGIN;

LOCK TABLE accounts, transaction IN ACCESS EXCLUSIVE MODE;

ALTER TABLE transaction ADD COLUMN account_number VARCHAR(15);

UPDATE transaction AS t
SET account_number = a.account_number
FROM accounts AS a
WHERE t.account_id = a.id;

ALTER TABLE transaction
    ALTER COLUMN account_number SET NOT NULL,
    DROP COLUMN account_id;

ALTER TABLE accounts DROP COLUMN id;
ALTER TABLE accounts ADD PRIMARY KEY (account_number);

ALTER TABLE transaction
    ADD FOREIGN KEY (account_number) REFERENCES accounts(account_number);

COMMIT;
