package com.vidaplus.sghss.service;

import com.vidaplus.sghss.dto.AuthResponseDTO;
import com.vidaplus.sghss.dto.LoginRequestDTO;
import com.vidaplus.sghss.domain.Usuario;
import com.vidaplus.sghss.exception.NegocioException;
import com.vidaplus.sghss.repository.UsuarioRepository;
import com.vidaplus.sghss.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponseDTO login(LoginRequestDTO request) {

        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new NegocioException("Usuário não encontrado"));

        if (!usuario.getAtivo()) {
            throw new NegocioException("Usuário inativo");
        }

        if (!passwordEncoder.matches(request.getSenha(), usuario.getSenha())) {
            throw new NegocioException("Senha inválida");
        }

        String token = jwtUtil.generateToken(usuario);

        return new AuthResponseDTO(
                token,
                usuario.getTipo().name(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getId()
        );
    }
}
