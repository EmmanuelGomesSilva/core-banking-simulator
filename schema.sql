
CREATE TABLE clientes (
    id UUID PRIMARY KEY NOT NULL,
    nome VARCHAR(150) NOT NULL,
    cpf VARCHAR(11) NOT NULL UNIQUE,
    email VARCHAR(150) NOT NULL UNIQUE
);

CREATE TABLE contas (
    id UUID PRIMARY KEY NOT NULL,
    numero_conta VARCHAR(20) NOT NULL UNIQUE,
    saldo NUMERIC(19,2) NOT NULL,
    tipo_conta VARCHAR(20) NOT NULL,
    id_cliente UUID NOT NULL,

    CONSTRAINT fk_conta_cliente
        FOREIGN KEY (id_cliente)
        REFERENCES clientes(id)
        ON DELETE CASCADE
);

CREATE TABLE transacoes (
    id UUID PRIMARY KEY NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    valor NUMERIC(19,2) NOT NULL,
    data_hora TIMESTAMP NOT NULL,
    conta_origem_id UUID NOT NULL,
    conta_destino_id UUID,

    CONSTRAINT fk_transacao_conta_origem
        FOREIGN KEY (conta_origem_id)
        REFERENCES contas(id)
        ON DELETE RESTRICT,

    CONSTRAINT fk_transacao_conta_destino
        FOREIGN KEY (conta_destino_id)
        REFERENCES contas(id)
        ON DELETE RESTRICT
);