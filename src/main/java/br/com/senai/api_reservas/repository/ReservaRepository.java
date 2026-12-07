package br.com.senai.api_reservas.repository;

import br.com.senai.api_reservas.entity.Reserva;
import br.com.senai.api_reservas.enums.StatusReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    @Query("""
        SELECT COUNT(r) > 0 FROM Reserva r
        WHERE r.sala.id = :salaId
          AND r.status = :status
          AND r.dataHoraInicio < :fim
          AND r.dataHoraFim > :inicio
          AND r.id <> :ignorarId
    """)
    boolean existeConflito(Long salaId, StatusReserva status,
                           LocalDateTime inicio, LocalDateTime fim, Long ignorarId);

    @Query("""
        SELECT r FROM Reserva r
        WHERE (:salaId IS NULL OR r.sala.id = :salaId)
          AND (:status IS NULL OR r.status = :status)
        ORDER BY r.dataHoraInicio
    """)
    List<Reserva> filtrar(Long salaId, StatusReserva status);
}