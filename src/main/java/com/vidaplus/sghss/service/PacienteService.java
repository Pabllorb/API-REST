package com.vidaplus.sghss.service;

import com.vidaplus.sghss.dto.PacienteRequestDTO;
import com.vidaplus.sghss.domain.Paciente;
import com.vidaplus.sghss.domain.Usuario;
import com.vidaplus.sghss.repository.PacienteRepository;
import com.vidaplus.sghss.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PacienteService {
    
    private final PacienteRepository pacienteRepository;
    private final UsuarioRepository usuarioRepository;
    
    public PacienteService(PacienteRepository pacienteRepository, 
                          UsuarioRepository usuarioRepository) {
        this.pacienteRepository = pacienteRepository;
        this.usuarioRepository = usuarioRepository;
    }
    
    public Paciente criarPaciente(PacienteRequestDTO request) {
        if (pacienteRepository.existsByUsuarioId(request.getUsuarioId())) {
            throw new RuntimeException("Paciente já cadastrado para este usuário");
        }
        
        Usuario usuario = usuarioRepository.findById(request.getUsuarioId())
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        
        if (usuario.getTipo() != Usuario.TipoUsuario.PACIENTE) {
            throw new RuntimeException("Usuário não é do tipo paciente");
        }
        
        Paciente paciente = new Paciente();
        paciente.setUsuario(usuario);
        paciente.setDataNascimento(request.getDataNascimento());
        paciente.setTipoSanguineo(request.getTipoSanguineo());
        paciente.setAlergias(request.getAlergias());
        paciente.setMedicamentos(request.getMedicamentos());
        paciente.setHistoricoMedico(request.getHistoricoMedico());
        paciente.setContatoEmergencia(request.getContatoEmergencia());
        paciente.setTelefoneEmergencia(request.getTelefoneEmergencia());
        paciente.setConvenioMedico(request.getConvenioMedico());
        paciente.setNumeroConvenio(request.getNumeroConvenio());
        paciente.setObservacoes(request.getObservacoes());
        
        return pacienteRepository.save(paciente);
    }
    
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }
    
    public Paciente buscarPorId(Long id) {
        return pacienteRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));
    }
    
    public Paciente buscarPorUsuarioId(Long usuarioId) {
        return pacienteRepository.findByUsuarioId(usuarioId)
            .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));
    }
    
    public Paciente atualizarPaciente(Long id, PacienteRequestDTO request) {
        Paciente paciente = buscarPorId(id);
        
        paciente.setDataNascimento(request.getDataNascimento());
        paciente.setTipoSanguineo(request.getTipoSanguineo());
        paciente.setAlergias(request.getAlergias());
        paciente.setMedicamentos(request.getMedicamentos());
        paciente.setHistoricoMedico(request.getHistoricoMedico());
        paciente.setContatoEmergencia(request.getContatoEmergencia());
        paciente.setTelefoneEmergencia(request.getTelefoneEmergencia());
        paciente.setConvenioMedico(request.getConvenioMedico());
        paciente.setNumeroConvenio(request.getNumeroConvenio());
        paciente.setObservacoes(request.getObservacoes());
        
        return pacienteRepository.save(paciente);
    }
    
    public void deletarPaciente(Long id) {
        Paciente paciente = buscarPorId(id);
        pacienteRepository.delete(paciente);
    }
}