package br.com.senai.api_reservas.controller;

import br.com.senai.api_reservas.dto.CancelamentoResponseDTO;
import br.com.senai.api_reservas.dto.ReservaRequestDTO;
import br.com.senai.api_reservas.dto.ReservaResponseDTO;
import br.com.senai.api_reservas.enums.StatusReserva;
import br.com.senai.api_reservas.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService service;

    public ReservaController(ReservaService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ReservaResponseDTO> cadastrar(@RequestBody @Valid ReservaRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(dto));
    }

    @GetMapping
    public List<ReservaResponseDTO> listar(
            @RequestParam(required = false) Long salaId,
            @RequestParam(required = false) StatusReserva status
            ) {
        return service.listar(salaId, status);
    }

    @GetMapping("/{id}")
    public ReservaResponseDTO buscarPorId(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ReservaResponseDTO atualizar(
            @PathVariable Long id,
            @RequestBody @Valid ReservaRequestDTO dto
    ) {
        return service.atualizar(id,dto);
    }

    @PatchMapping("/{id}/cancelamento")
    public CancelamentoResponseDTO cancelar(@PathVariable Long id){
        return service.cancelar(id);
    }
}












