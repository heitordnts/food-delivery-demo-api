CREATE TABLE app_user (
  id BIGSERIAL PRIMARY KEY,
  email varchar(64) NOT NULL UNIQUE,
  password varchar(255) NOT NULL,
  role varchar(32) NOT NULL,
  created_at timestamp DEFAULT now()
);

CREATE TABLE restaurant (
  id BIGSERIAL PRIMARY KEY,
  owner_id BIGINT NOT NULL REFERENCES app_user(id),
  name varchar(64) NOT NULL,
  description text,
  created_at timestamp DEFAULT now()
);

CREATE TABLE meal (
  id BIGSERIAL PRIMARY KEY,
  restaurant_id BIGINT NOT NULL REFERENCES restaurant(id) ON DELETE CASCADE,
  name varchar(64) NOT NULL,
  description text,
  price numeric(12,2) NOT NULL,
  created_at timestamp DEFAULT now()
);
--
--CREATE TABLE coupon (
--  id SERIAL PRIMARY KEY,
--  code varchar(32) NOT NULL UNIQUE,
--  percent integer NOT NULL, -- 0-100
--  expires_at timestamp
--);
--
--CREATE TYPE order_status AS ENUM ('PLACED','CANCELED','PROCESSING','IN_ROUTE','DELIVERED','RECEIVED');
--
--CREATE TABLE "order" (
--  id BIGSERIAL PRIMARY KEY,
--  customer_id BIGINT NOT NULL REFERENCES app_user(id),
--  restaurant_id BIGINT NOT NULL REFERENCES restaurant(id),
--  tip numeric(12,2) DEFAULT 0,
--  coupon_id BIGINT REFERENCES coupon(id),
--  total numeric(12,2) NOT NULL,
--  status order_status NOT NULL DEFAULT 'PLACED',
--  created_at timestamp DEFAULT now()
--);
--
--CREATE TABLE order_item (
--  id BIGSERIAL PRIMARY KEY,
--  order_id BIGINT NOT NULL REFERENCES "order"(id) ON DELETE CASCADE,
--  meal_id BIGINT NOT NULL REFERENCES meal(id),
--  qty integer NOT NULL,
--  price numeric(12,2) NOT NULL -- price at the moment of order
--);
--
--CREATE TABLE order_status_history (
--  id BIGSERIAL PRIMARY KEY,
--  order_id BIGINT NOT NULL REFERENCES "order"(id) ON DELETE CASCADE,
--  status order_status NOT NULL,
--  changed_at timestamp DEFAULT now(),
--  changed_by BIGINT REFERENCES app_user(id)
--);
