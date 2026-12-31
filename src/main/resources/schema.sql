CREATE TABLE IF NOT EXISTS usuarios (
  id                SERIAL NOT NULL,
  nome              VARCHAR(50) NOT NULL,
  email             VARCHAR(255) NOT NULL,
  login             VARCHAR(255) NOT NULL,
  senha             VARCHAR(255) NOT NULL,
  tipo_usuario      INTEGER NOT NULL,
  rua               VARCHAR(255) NOT NULL,
  numero            VARCHAR(10) NOT NULL,
  cep               VARCHAR(8) NOT NULL,
  cidade            VARCHAR(255) NOT NULL,
  criado_em         TIMESTAMP NOT NULL DEFAULT NOW(),
  alterado_em       TIMESTAMP NOT NULL DEFAULT NOW(),
  CONSTRAINT pk_usuario PRIMARY KEY (id),
  CONSTRAINT uq_email_usuario UNIQUE (email),
  CONSTRAINT uq_login_usuario UNIQUE (login)
);
