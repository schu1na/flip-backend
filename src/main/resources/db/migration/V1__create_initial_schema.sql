CREATE TYPE conta_tipo AS ENUM (
  'CONTA_CORRENTE',
  'DINHEIRO_FISICO',
  'CARTAO_CREDITO'
);

CREATE TYPE transacao_tipo AS ENUM (
  'RECEITA',
  'DESPESA',
  'TRANSFERENCIA'
);

CREATE TYPE transacao_status AS ENUM (
  'EFETIVADA',
  'PENDENTE',
  'PLANEJADA'
);

CREATE TYPE frequencia_tipo AS ENUM (
  'DIARIA',
  'SEMANAL',
  'MENSAL',
  'ANUAL'
);

CREATE TABLE usuario (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  nome varchar NOT NULL,
  email varchar UNIQUE NOT NULL,
  senha_hash varchar NOT NULL,
  criado_em timestamptz DEFAULT now()
);

CREATE TABLE conta (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  id_usuario uuid,
  nome varchar,
  tipo conta_tipo,
  saldo_inicial numeric(19, 2),
  criada_em timestamptz DEFAULT now()
);

CREATE TABLE transacao (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  id_conta uuid,
  id_padrao_recorrencia uuid,
  id_transferencia uuid,
  valor numeric(19, 2),
  tipo transacao_tipo,
  status transacao_status,
  descricao varchar,
  data_transacao timestamptz
);

CREATE TABLE tag (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  id_usuario uuid,
  nome varchar,
  descricao varchar,
  cor_hex varchar
);

CREATE TABLE transacao_tag (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  id_transacao uuid,
  id_tag uuid
);

CREATE TABLE padrao_recorrencia (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  id_conta uuid,
  descricao varchar,
  valor numeric(19, 2),
  tipo transacao_tipo,
  frequencia frequencia_tipo,
  dia_vencimento int,
  data_inicio timestamp,
  data_fim timestamp,
  ativo boolean DEFAULT true
);

COMMENT ON COLUMN usuario.senha_hash IS 'Armazenar apenas o hash criptografado (ex: BCrypt)';

COMMENT ON COLUMN conta.nome IS 'Ex: Carteira Física, Itaú';

COMMENT ON COLUMN transacao.id_padrao_recorrencia IS 'Pode ser nulo. Se preenchido, sabemos que veio de uma recorrência';

COMMENT ON COLUMN transacao.valor IS 'Valor da transação';

COMMENT ON COLUMN transacao.data_transacao IS 'Data em que ocorreu ou ocorrerá (para gastos futuros)';

COMMENT ON COLUMN tag.cor_hex IS 'Cor da tag no Frontend';

COMMENT ON COLUMN padrao_recorrencia.descricao IS 'Ex: Assinatura Spotify';

COMMENT ON COLUMN padrao_recorrencia.dia_vencimento IS 'Dia do mês em que costuma cair. Ex: 15';

COMMENT ON COLUMN padrao_recorrencia.data_inicio IS 'A partir de quando essa regra vale';

COMMENT ON COLUMN padrao_recorrencia.data_fim IS 'Pode ser nulo se for uma assinatura contínua';

COMMENT ON COLUMN padrao_recorrencia.ativo IS 'Se você cancelar o Spotify, muda para false';

ALTER TABLE conta ADD FOREIGN KEY (id_usuario) REFERENCES usuario (id) DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE transacao ADD FOREIGN KEY (id_conta) REFERENCES conta (id) DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE transacao ADD FOREIGN KEY (id_padrao_recorrencia) REFERENCES padrao_recorrencia (id) DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE transacao_tag ADD FOREIGN KEY (id_transacao) REFERENCES transacao (id) DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE transacao_tag ADD FOREIGN KEY (id_tag) REFERENCES tag (id) DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE padrao_recorrencia ADD FOREIGN KEY (id_conta) REFERENCES conta (id) DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE tag ADD FOREIGN KEY (id_usuario) REFERENCES usuario (id) DEFERRABLE INITIALLY IMMEDIATE;