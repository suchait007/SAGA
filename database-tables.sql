-- saga_records.deliveries definition

-- Drop table

-- DROP TABLE saga_records.deliveries;

CREATE TABLE saga_records.deliveries (
	id varchar(50) NOT NULL,
	saga_id varchar(50) NOT NULL,
	order_id varchar(50) NOT NULL,
	driver_id varchar(50) NULL,
	status varchar(50) NOT NULL,
	pickup_address text NULL,
	delivery_address text NULL,
	payload text NULL,
	created_at timestamp NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at timestamp NULL DEFAULT CURRENT_TIMESTAMP
);


-- saga_records.deliveries foreign keys

-- saga_records.delivery_addresses definition

-- Drop table

-- DROP TABLE saga_records.delivery_addresses;

CREATE TABLE saga_records.delivery_addresses (
	id varchar(500) NOT NULL,
	order_id varchar(50) NOT NULL,
	street varchar(200) NOT NULL,
	city varchar(100) NOT NULL,
	state varchar(100) NULL,
	zip_code varchar(20) NOT NULL,
	phone varchar(20) NULL
);


-- saga_records.delivery_addresses foreign keys


-- saga_records.order_items definition

-- Drop table

-- DROP TABLE saga_records.order_items;

CREATE TABLE saga_records.order_items (
	id varchar(500) NOT NULL,
	order_id varchar(50) NOT NULL,
	item_id varchar(50) NOT NULL,
	item_name varchar(100) NOT NULL,
	quantity int4 NOT NULL,
	price numeric(10, 2) NOT NULL
);


-- saga_records.order_items foreign keys

-- saga_records.order_saga definition

-- Drop table

-- DROP TABLE saga_records.order_saga;

CREATE TABLE saga_records.order_saga (
	saga_id varchar(500) NOT NULL,
	order_id varchar(50) NOT NULL,
	current_state varchar(50) NOT NULL,
	payment_txn_id varchar(50) NULL,
	restaurant_confirmation_id varchar(50) NULL,
	delivery_assignment_id varchar(50) NULL,
	created_at timestamp NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at timestamp NULL DEFAULT CURRENT_TIMESTAMP,
	CONSTRAINT order_saga_pkey PRIMARY KEY (saga_id)
);

-- saga_records.orders definition

-- Drop table

-- DROP TABLE saga_records.orders;

CREATE TABLE saga_records.orders (
	order_id varchar(500) NOT NULL,
	customer_id varchar(50) NOT NULL,
	restaurant_id varchar(50) NULL,
	total_amount numeric(10, 2) NOT NULL,
	status varchar(50) NOT NULL,
	created_at timestamp NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at timestamp NULL DEFAULT CURRENT_TIMESTAMP,
	CONSTRAINT orders_pkey PRIMARY KEY (order_id)
);


-- saga_records.outbox definition

-- Drop table

-- DROP TABLE saga_records.outbox;

CREATE TABLE saga_records.outbox (
	id varchar(50) NOT NULL,
	aggregate_type varchar(100) NOT NULL,
	aggregate_id varchar(50) NOT NULL,
	event_type varchar(100) NOT NULL,
	topic varchar(100) NOT NULL,
	payload text NOT NULL,
	status varchar(20) NULL DEFAULT 'PENDING'::character varying,
	created_at timestamp NULL DEFAULT CURRENT_TIMESTAMP,
	processed_at timestamp NULL,
	CONSTRAINT outbox_pkey PRIMARY KEY (id)
);


-- saga_records.payments definition

-- Drop table

-- DROP TABLE saga_records.payments;

CREATE TABLE saga_records.payments (
	id varchar(50) NOT NULL,
	saga_id varchar(50) NOT NULL,
	order_id varchar(50) NOT NULL,
	customer_id varchar(50) NOT NULL,
	amount numeric(10, 2) NOT NULL,
	status varchar(50) NOT NULL,
	transaction_id varchar(50) NULL,
	payload text NULL,
	created_at timestamp NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at timestamp NULL DEFAULT CURRENT_TIMESTAMP,
	CONSTRAINT payments_pkey PRIMARY KEY (id)
);


-- saga_records.restaurants definition

-- Drop table

-- DROP TABLE saga_records.restaurants;

CREATE TABLE saga_records.restaurants (
	id varchar(50) NOT NULL,
	saga_id varchar(50) NOT NULL,
	order_id varchar(50) NOT NULL,
	restaurant_id varchar(50) NOT NULL,
	status varchar(50) NOT NULL,
	confirmation_id varchar(50) NULL,
	payload text NULL,
	created_at timestamp NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at timestamp NULL DEFAULT CURRENT_TIMESTAMP,
	CONSTRAINT restaurants_pkey PRIMARY KEY (id)
);






