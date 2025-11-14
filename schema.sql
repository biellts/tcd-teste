-- Script inicial para PostgreSQL (exemplo)
CREATE TABLE clientes (
  id SERIAL PRIMARY KEY,
  nome VARCHAR(150) NOT NULL,
  email VARCHAR(150) UNIQUE NOT NULL,
  contato VARCHAR(50),
  senha VARCHAR(255) NOT NULL
);

CREATE TABLE profissionais (
  id SERIAL PRIMARY KEY,
  nome VARCHAR(150) NOT NULL,
  especialidade VARCHAR(100),
  horario_trabalho VARCHAR(200)
);

CREATE TABLE espacos_atendimento (
  id SERIAL PRIMARY KEY,
  nome VARCHAR(100) NOT NULL,
  tipo VARCHAR(50)
);

CREATE TABLE servicos (
  id SERIAL PRIMARY KEY,
  nome VARCHAR(150) NOT NULL,
  duracao INTEGER,
  preco NUMERIC(10,2)
);

CREATE TABLE agendamentos (
  id SERIAL PRIMARY KEY,
  cliente_id INTEGER REFERENCES clientes(id),
  profissional_id INTEGER REFERENCES profissionais(id),
  espaco_id INTEGER REFERENCES espacos_atendimento(id),
  servico_id INTEGER REFERENCES servicos(id),
  data DATE,
  hora TIME,
  status VARCHAR(50),
  observacao TEXT
);
