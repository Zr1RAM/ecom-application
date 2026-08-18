-- 1. Add phone column
ALTER TABLE users ADD COLUMN IF NOT EXISTS phone VARCHAR(20);

-- 2. Add role column with a default value so existing rows are populated
ALTER TABLE users ADD COLUMN IF NOT EXISTS role VARCHAR(20) NOT NULL DEFAULT 'CUSTOMER';

-- 3. (Optional) Remove the default if you want application logic to manage defaults going forward
ALTER TABLE users ALTER COLUMN role DROP DEFAULT;