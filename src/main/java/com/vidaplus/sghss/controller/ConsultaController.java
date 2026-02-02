package com.vidaplus.sghss.controller;

import com.vidaplus.sghss.domain.Consulta;
import com.vidaplus.sghss.dto.ConsultaRequestDTO;
import com.vidaplus.sghss.service.ConsultaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @PostMapping
    public ResponseEntity<Consulta> criarConsulta(
            @Valid @RequestBody ConsultaRequestDTO request
    ) {
        Consulta consulta = consultaService.criarConsulta(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(consulta);
    }

    @GetMapping
    public ResponseEntity<List<Consulta>> listarConsultas() {
        return ResponseEntity.ok(consultaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Consulta> buscarConsulta(@PathVariable Long id) {
        return ResponseEntity.ok(consultaService.buscarPorId(id));
    }
    
    @PatchMapping("/{id}/status/{status}")
    public ResponseEntity<Consulta> atualizarStatus(
            @PathVariable Long id,
            @PathVariable Consulta.StatusConsulta status
    ) {
        Consulta consulta = consultaService.atualizarStatus(id, status);
        return ResponseEntity.ok(consulta);
    }

}
