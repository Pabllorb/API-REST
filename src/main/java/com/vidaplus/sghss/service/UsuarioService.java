package com.vidaplus.sghss.service;

import com.vidaplus.sghss.domain.Usuario;
import com.vidaplus.sghss.dto.UsuarioRequestDTO;
import com.vidaplus.sghss.exception.NegocioException;
import com.vidaplus.sghss.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario criarUsuario(UsuarioRequestDTO request) {

        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new NegocioException("Email já cadastrado");
        }

        Usuario usuario = request.toEntity();
        usuario.setSenha(passwordEncoder.encode(request.getSenha()));

        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new NegocioException("Usuário não encontrado"));
    }

    public Usuario atualizarUsuario(Long id, UsuarioRequestDTO request) {

        Usuario usuario = buscarPorId(id);

        if (request.getNome() != null)
            usuario.setNome(request.getNome());

        if (request.getEmail() != null)
            usuario.setEmail(request.getEmail());

        if (request.getSenha() != null && !request.getSenha().isEmpty())
            usuario.setSenha(passwordEncoder.encode(request.getSenha()));

        if (request.getTelefone() != null)
            usuario.setTelefone(request.getTelefone());

        if (request.getEndereco() != null)
            usuario.setEndereco(request.getEndereco());

        if (request.getTipo() != null)
            usuario.setTipo(request.getTipo());

        return usuarioRepository.save(usuario);
    }

    public void deletarUsuario(Long id) {
        Usuario usuario = buscarPorId(id);
        usuario.setAtivo(false);
        usuarioRepository.save(usuario);
    }
}
