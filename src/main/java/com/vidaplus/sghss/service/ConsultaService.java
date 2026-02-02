package com.vidaplus.sghss.service;

import com.vidaplus.sghss.domain.Consulta;
import com.vidaplus.sghss.domain.Paciente;
import com.vidaplus.sghss.domain.Usuario;
import com.vidaplus.sghss.dto.ConsultaRequestDTO;
import com.vidaplus.sghss.exception.NegocioException;
import com.vidaplus.sghss.repository.ConsultaRepository;
import com.vidaplus.sghss.repository.PacienteRepository;
import com.vidaplus.sghss.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final UsuarioRepository usuarioRepository;

    public ConsultaService(
            ConsultaRepository consultaRepository,
            PacienteRepository pacienteRepository,
            UsuarioRepository usuarioRepository
    ) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Consulta criarConsulta(ConsultaRequestDTO request) {

        Paciente paciente = pacienteRepository.findById(request.getPacienteId())
                .orElseThrow(() -> new NegocioException("Paciente não encontrado"));

        Usuario medico = usuarioRepository.findById(request.getMedicoId())
                .orElseThrow(() -> new NegocioException("Médico não encontrado"));

        if (medico.getTipo() != Usuario.TipoUsuario.MEDICO) {
            throw new NegocioException("Usuário não é médico");
        }

        Consulta consulta = new Consulta();
        consulta.setPaciente(paciente);
        consulta.setMedico(medico);
        consulta.setDataHora(request.getDataHora());
        consulta.setStatus(Consulta.StatusConsulta.AGENDADA);
        consulta.setObservacoes(request.getObservacoes());

        return consultaRepository.save(consulta);
    }
    
    
    public Consulta atualizarStatus(Long id, Consulta.StatusConsulta status) {
        Consulta consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consulta não encontrada"));

        consulta.setStatus(status);

        return consultaRepository.save(consulta);
    }
    
    public Consulta atualizarObservacoes(Long idConsulta, String observacoes) {
        Consulta consulta = consultaRepository.findById(idConsulta)
                .orElseThrow(() -> new RuntimeException("Consulta não encontrada"));

        consulta.setObservacoes(observacoes);
        consulta.setDataAtualizacao(LocalDateTime.now());

        return consultaRepository.save(consulta);
    }

    public List<Consulta> listarTodas() {
        return consultaRepository.findAll();
    }

    public Consulta buscarPorId(Long id) {
        return consultaRepository.findById(id)
                .orElseThrow(() -> new NegocioException("Consulta não encontrada"));
    }
    
    public void deletarConsulta(Long id) {
        Consulta consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consulta não encontrada"));

        consultaRepository.delete(consulta);
    }

}
