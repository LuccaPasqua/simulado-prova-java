CREATE TABLE reservas (
    id BIGSERIAL PRIMARY KEY,
    responsavel VARCHAR(150) NOT NULL,
    email_responsavel VARCHAR(150)NOT NULL,
    quantidade_participante INTEGER NOT NULL,
    data_hora_inicio TIMESTAMP NOT NULL,
    data_hora_fim TIMESTAMP NOT NULL,
    finalidade VARCHAR(255) NOT NULL,
    status VARCHAR(20) NOT NULL,
    sala_id BIGINT NOT NULL,
    CONSTRAINT fk_reservas_sala FOREIGN KEY (sala_id) REFERENCES salas (id)
)