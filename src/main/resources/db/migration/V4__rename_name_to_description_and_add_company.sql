ALTER TABLE transactions RENAME COLUMN name TO description;
ALTER TABLE transactions ADD COLUMN company VARCHAR(255);
