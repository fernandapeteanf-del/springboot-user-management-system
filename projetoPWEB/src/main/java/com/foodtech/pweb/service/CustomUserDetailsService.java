package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.Usuario;
import com.foodtech.pweb.repository.UsuarioRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Integração do Spring Security com a base persistida de usuários via JPA.
 * Permite autenticação por nome de usuário (username) ou e-mail.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public CustomUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        if (login == null || login.isBlank()) {
            throw new UsernameNotFoundException("Credenciais não informadas.");
        }

        String normalized = login.trim();
        Usuario usuario = usuarioRepository.findByUsernameIgnoreCase(normalized)
                .or(() -> usuarioRepository.findByEmailIgnoreCase(normalized))
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + normalized));

        boolean enabled = Boolean.TRUE.equals(usuario.getAtivo());

        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getSenha())
                .disabled(!enabled)
                .authorities(List.of(new SimpleGrantedAuthority(usuario.getPerfil().getAuthority())))
                .build();
    }
}
