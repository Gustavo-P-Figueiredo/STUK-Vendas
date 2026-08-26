CREATE TABLE pedido (
   pedido_id BIGINT NOT NULL,
   cliente_id BIGINT,
   endereco VARCHAR(255),
   codigo_ratreio VARCHAR(255),
   status_pedido VARCHAR(50),
   valor_total NUMERIC(19, 2),
   quant_itens INT NOT NULL,
   motivo_cancelamento VARCHAR(255),
   CONSTRAINT pk_pedido PRIMARY KEY (pedido_id)
);

CREATE TABLE itens_pedido (

    itens_pedido_id BIGINT NOT NULL,
    produto_id      BIGINT,
    valor           NUMERIC(19, 2),
    quantidade      INT    NOT NULL,
    pedido_id       BIGINT,
    CONSTRAINT pk_itens_pedido PRIMARY KEY (itens_pedido_id),
    CONSTRAINT fk_itens_pedido_on_pedido FOREIGN KEY (pedido_id) REFERENCES pedido (pedido_id)
);