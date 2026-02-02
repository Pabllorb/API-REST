package com.vidaplus.sghss.controller;

import com.vidaplus.sghss.dto.PacienteRequestDTO;
import com.vidaplus.sghss.domain.Paciente;
import com.vidaplus.sghss.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {
    
    private final PacienteService pacienteService;
    
    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }
    
    @PostMapping
    public ResponseEntity<Paciente> criarPaciente(@Valid @RequestBody PacienteRequestDTO request) {
        Paciente paciente = pacienteService.criarPaciente(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(paciente);
    }
    
    @GetMapping
    public ResponseEntity<List<Paciente>> listarPacientes() {
        List<Paciente> pacientes = pacienteService.listarTodos();
        return ResponseEntity.ok(pacientes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Paciente> buscarPaciente(@PathVariable Long id) {
        Paciente paciente = pacienteService.buscarPorId(id);
        return ResponseEntity.ok(paciente);
    }
    
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<Paciente> buscarPacientePorUsuario(@PathVariable Long usuarioId) {
        Paciente paciente = pacienteService.buscarPorUsuarioId(usuarioId);
        return ResponseEntity.ok(paciente);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Paciente> atualizarPaciente(
            @PathVariable Long id, 
            @Valid @RequestBody PacienteRequestDTO request) {
        Paciente paciente = pacienteService.atualizarPaciente(id, request);
        return ResponseEntity.ok(paciente);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPaciente(@PathVariable Long id) {
        pacienteService.deletarPaciente(id);
        return ResponseEntity.noContent().build();
    }
}