
USE DesabafosAnonimos;

-- 1. CADASTRA UMA NOVA MENSAGEM

CREATE OR ALTER PROCEDURE usp_inserir_mensagem
    @assunto VARCHAR(100),
    @conteudo VARCHAR(1000),
    @turma_origem VARCHAR(50),
    @grau_urgencia VARCHAR(10)
    AS
BEGIN
    SET NOCOUNT ON;

    IF @grau_urgencia NOT IN ('BAIXA', 'MEDIA', 'ALTA')
BEGIN
        THROW 50001, 'Grau de urgencia invalido.', 1;
END;

INSERT INTO mensagem_acolhimento
(
    assunto,
    conteudo,
    turma_origem,
    grau_urgencia,
    respondida,
    data_envio
)
    OUTPUT inserted.*
VALUES
    (
    @assunto,
    @conteudo,
    @turma_origem,
    @grau_urgencia,
    0,
    CAST(GETDATE() AS DATE)
    );
END;
GO


--  LISTA TODAS AS MENSAGENS

CREATE OR ALTER PROCEDURE usp_listar_mensagens
    AS
BEGIN
    SET NOCOUNT ON;

SELECT *
FROM mensagem_acolhimento
ORDER BY data_envio DESC, id DESC;
END;
GO


--  BUSCA A MENSAGEM PELO ID

CREATE OR ALTER PROCEDURE usp_buscar_mensagem
    @id BIGINT
    AS
BEGIN
    SET NOCOUNT ON;

SELECT *
FROM mensagem_acolhimento
WHERE id = @id;
END;
GO



--  EXCLUI UMA MENSAGEM


CREATE OR ALTER PROCEDURE usp_excluir_mensagem
    @id BIGINT
    AS
BEGIN
    SET NOCOUNT ON;

DELETE FROM mensagem_acolhimento
WHERE id = @id;

IF @@ROWCOUNT = 0
BEGIN
        THROW 50002, 'Mensagem nao encontrada.', 1;
END;
END;
GO



-- MARCA A MENSAGEM COMO RESPONDIDA


CREATE OR ALTER PROCEDURE usp_atender_mensagem
    @id BIGINT
    AS
BEGIN
    SET NOCOUNT ON;

UPDATE mensagem_acolhimento
SET respondida = 1
    OUTPUT inserted.*
WHERE id = @id;

IF @@ROWCOUNT = 0
BEGIN
        THROW 50002, 'Mensagem nao encontrada.', 1;
END;
END;
GO
