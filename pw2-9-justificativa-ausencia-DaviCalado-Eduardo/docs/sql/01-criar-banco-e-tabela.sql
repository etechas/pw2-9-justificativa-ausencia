IF DB_ID('EscolaDB') IS NULL
BEGIN
    CREATE DATABASE EscolaDB;
END;
USE EscolaDB;
IF OBJECT_ID('dbo.justificativa_ausencia', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.justificativa_ausencia (
        id BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
        matricula_aluno VARCHAR(20) NOT NULL,
        motivo VARCHAR(20) NOT NULL,
        data_inicio DATE NOT NULL,
        dias_afastamento INT NOT NULL,
        data_fim DATE NOT NULL,
        status VARCHAR(20) NOT NULL,
        CONSTRAINT CK_justificativa_motivo
            CHECK (motivo IN ('SAUDE', 'TRABALHO', 'LUTO', 'OUTRO')),
        CONSTRAINT CK_justificativa_dias
            CHECK (dias_afastamento BETWEEN 1 AND 365),
        CONSTRAINT CK_justificativa_status
            CHECK (status IN ('EM_ANALISE', 'ACEITO', 'RECUSADO'))
    );
END;
