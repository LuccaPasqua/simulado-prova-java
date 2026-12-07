package br.com.senai.api_reservas.controller;

import br.com.senai.api_reservas.dto.SalasRequestDTO;
import br.com.senai.api_reservas.dto.SalasResponseDTO;
import br.com.senai.api_reservas.service.SalaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salas")
public class SalaController {
    private final SalaService service;

    public SalaController(SalaService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<SalasResponseDTO> cadastrar(@RequestBody @Valid SalasRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(dto));
    }

    @GetMapping
    public List<SalasResponseDTO> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public SalasResponseDTO buscarPorId(@PathVariable Long id){
        return service.buscarPorId(id);
    }
}
