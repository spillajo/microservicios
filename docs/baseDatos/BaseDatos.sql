/*
	BASE DE DATOS POSTGRESQL
*/

-- public.cliente definition
-- Drop table
-- DROP TABLE public.cliente;

CREATE TABLE public.cliente (
	id int8 NOT NULL,
	cliente_id varchar(255) NULL,
	contrasena varchar(255) NULL,
	direccion varchar(255) NULL,
	edad int4 NOT NULL,
	estado bool NOT NULL,
	genero varchar(255) NULL,
	identificacion varchar(255) NULL,
	nombre varchar(255) NULL,
	telefono varchar(255) NULL,
	CONSTRAINT cliente_pkey PRIMARY KEY (id)
);



-- public.cuenta definition
-- Drop table
-- DROP TABLE public.cuenta;
CREATE TABLE public.cuenta (
	id int8 NOT NULL,
	estado bool NULL,
	numero_cuenta varchar(255) NULL,
	saldo_inicial numeric(38, 2) NULL,
	tipo_cuenta varchar(255) NULL,
	cliente_id int8 NULL,
	CONSTRAINT cuenta_pkey PRIMARY KEY (id)
);


-- public.cuenta foreign keys
ALTER TABLE public.cuenta ADD CONSTRAINT fk4p224uogyy5hmxvn8fwa2jlug FOREIGN KEY (cliente_id) REFERENCES public.cliente(id);



-- public.movimiento definition
-- Drop table
-- DROP TABLE public.movimiento;
CREATE TABLE public.movimiento (
	id int8 NOT NULL,
	fecha timestamp(6) NULL,
	saldo_disponible numeric(38, 2) NULL,
	tipo_movimiento varchar(255) NULL,
	valor numeric(38, 2) NULL,
	cuenta_id int8 NULL,
	CONSTRAINT movimiento_pkey PRIMARY KEY (id)
);


-- public.movimiento foreign keys
ALTER TABLE public.movimiento ADD CONSTRAINT fk4ea11fe7p3xa1kwwmdgi9f2fi FOREIGN KEY (cuenta_id) REFERENCES public.cuenta(id);