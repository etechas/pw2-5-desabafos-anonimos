
-- =========================================
-- BANCO DE DADOS: DESABAFOS ANÔNIMOS
-- =========================================

IF DB_ID('DesabafosAnonimos') IS NULL
BEGIN
    CREATE DATABASE DesabafosAnonimos;
END;

USE DesabafosAnonimos;

IF OBJECT_ID('mensagem_acolhimento', 'U') IS NULL
BEGIN
CREATE TABLE mensagem_acolhimento (
  id BIGINT IDENTITY(1,1) PRIMARY KEY,
  assunto VARCHAR(100) NOT NULL,
  conteudo VARCHAR(1000) NOT NULL,
  turma_origem VARCHAR(50) NOT NULL,
  grau_urgencia VARCHAR(10) NOT NULL,
  respondida BIT NOT NULL,
  data_envio DATETIME2 NOT NULL,

  CONSTRAINT CK_grau_urgencia
      CHECK (grau_urgencia IN ('BAIXA', 'MEDIA', 'ALTA'))
);
END;
