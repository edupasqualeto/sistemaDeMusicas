-- 1. Tabela Artista (com restrições de especialização PF/PJ)
CREATE TABLE artista (
    idArtista SERIAL PRIMARY KEY,
    nomeArtista VARCHAR(100) NOT NULL,
    paisOrigem VARCHAR(50) NOT NULL,
    tipoArtista INT NOT NULL CHECK (tipoArtista IN (1, 2)),
    cpf VARCHAR(14) UNIQUE,
    nomeCivil VARCHAR(100),
    cnpj VARCHAR(18) UNIQUE,
    razaoSocial VARCHAR(100),
    CONSTRAINT chk_tipo_artista CHECK (
        (tipoArtista = 1 AND cpf IS NOT NULL AND nomeCivil IS NOT NULL) OR
        (tipoArtista = 2 AND cnpj IS NOT NULL AND razaoSocial IS NOT NULL)
    )
);

-- 2. Tabela Lancamento (com restrições de Álbum, Single e EP)
CREATE TABLE lancamento (
    idLancamento SERIAL PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    dataLancamento DATE NOT NULL,
    genero VARCHAR(50) NOT NULL,
    capaUrl VARCHAR(255) NOT NULL,
    tipoLancamento INT NOT NULL CHECK (tipoLancamento IN (1, 2, 3)),
    tipoAlbum VARCHAR(30),
    conceito VARCHAR(100),
    versao VARCHAR(30),
    CONSTRAINT chk_tipo_lancamento CHECK (
        (tipoLancamento = 1 AND tipoAlbum IS NOT NULL) OR
        (tipoLancamento = 2 AND conceito IS NOT NULL) OR
        (tipoLancamento = 3 AND versao IS NOT NULL)
    )
);

-- 3. Tabela Plataforma Streaming
CREATE TABLE plataformaStreaming (
    idStreaming SERIAL PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    siteOficial VARCHAR(255) NOT NULL
);

-- 4. Tabela Musica (ISRC é texto de 12 caracteres, então não usa SERIAL)
CREATE TABLE musica (
    isrc VARCHAR(12) PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    duracao INT NOT NULL,
    idioma VARCHAR(30) NOT NULL,
    explicito BOOLEAN NOT NULL
);

-- 5. Tabela Certificacao
CREATE TABLE certificacao (
    idCertificacao SERIAL PRIMARY KEY,
    tipo VARCHAR(30) NOT NULL,
    entidadeEmissora VARCHAR(50) NOT NULL
);

-- 6. Relação Produz (Artista <-> Lancamento)
CREATE TABLE produz (
    idArtista INT NOT NULL,
    idLancamento INT NOT NULL,
    PRIMARY KEY (idArtista, idLancamento),
    FOREIGN KEY (idArtista) REFERENCES artista(idArtista) ON DELETE CASCADE,
    FOREIGN KEY (idLancamento) REFERENCES lancamento(idLancamento) ON DELETE CASCADE
);

-- 7. Relação Disponibiliza (Lancamento <-> Plataforma Streaming)
CREATE TABLE disponibiliza (
    idLancamento INT NOT NULL,
    idStreaming INT NOT NULL,
    dataPublicacao DATE NOT NULL,
    urlAcesso VARCHAR(255) NOT NULL,
    totalStreams BIGINT NOT NULL,
    PRIMARY KEY (idLancamento, idStreaming),
    FOREIGN KEY (idLancamento) REFERENCES lancamento(idLancamento) ON DELETE CASCADE,
    FOREIGN KEY (idStreaming) REFERENCES plataformaStreaming(idStreaming) ON DELETE CASCADE
);

-- 8. Relação Pertence (Lancamento <-> Musica)
CREATE TABLE pertence (
    idLancamento INT NOT NULL,
    isrc VARCHAR(12) NOT NULL,
    numeroFaixa INT NOT NULL,
    PRIMARY KEY (idLancamento, isrc),
    FOREIGN KEY (idLancamento) REFERENCES lancamento(idLancamento) ON DELETE CASCADE,
    FOREIGN KEY (isrc) REFERENCES musica(isrc) ON DELETE CASCADE
);

-- 9. Relação Honraria (Musica <-> Certificacao)
CREATE TABLE honraria (
    isrc VARCHAR(12) NOT NULL,
    idCertificacao INT NOT NULL,
    dataConquista DATE NOT NULL,
    PRIMARY KEY (isrc, idCertificacao),
    FOREIGN KEY (isrc) REFERENCES musica(isrc) ON DELETE CASCADE,
    FOREIGN KEY (idCertificacao) REFERENCES certificacao(idCertificacao) ON DELETE CASCADE
);

-- 10. Relação Participacao (Artista <-> Musica)
CREATE TABLE participacao (
    idArtista INT NOT NULL,
    isrc VARCHAR(12) NOT NULL,
    papel VARCHAR(50) NOT NULL,
    PRIMARY KEY (idArtista, isrc),
    FOREIGN KEY (idArtista) REFERENCES artista(idArtista) ON DELETE CASCADE,
    FOREIGN KEY (isrc) REFERENCES musica(isrc) ON DELETE CASCADE
);