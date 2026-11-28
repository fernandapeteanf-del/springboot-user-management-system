package com.foodtech.pweb.service;

import com.foodtech.pweb.dto.AlterarSenhaDTO;
import com.foodtech.pweb.dto.PerfilFormDTO;
import com.foodtech.pweb.dto.UsuarioFormDTO;
import com.foodtech.pweb.entity.PerfilUsuario;
import com.foodtech.pweb.entity.Usuario;
import com.foodtech.pweb.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> buscarPorUsername(String username) {
        return usuarioRepository.findByUsernameIgnoreCase(username);
    }

    @Transactional(readOnly = true)
    public long contar() {
        return usuarioRepository.count();
    }

    @Transactional(readOnly = true)
    public long contarPorPerfilAtivo(PerfilUsuario perfil) {
        return usuarioRepository.countByPerfilAndAtivoTrue(perfil);
    }

    public Usuario criar(UsuarioFormDTO dto) {
        String username = dto.getUsername().trim().toLowerCase();
        String email = dto.getEmail().trim().toLowerCase();

        if (usuarioRepository.existsByUsernameIgnoreCase(username)) {
            throw new IllegalArgumentException("Já existe um usuário cadastrado com o login '" + username + "'.");
        }
        if (usuarioRepository.existsByEmailIgnoreCase(email)) {
            throw new IllegalArgumentException("Já existe um usuário cadastrado com o e-mail '" + email + "'.");
        }
        if (dto.getSenha() == null || dto.getSenha().trim().length() < 6) {
            throw new IllegalArgumentException("A senha é obrigatória e deve ter no mínimo 6 caracteres.");
        }

        Usuario usuario = new Usuario();
        usuario.setNomeCompleto(dto.getNomeCompleto().trim());
        usuario.setUsername(username);
        usuario.setEmail(email);
        usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        usuario.setPerfil(dto.getPerfil() != null ? dto.getPerfil() : PerfilUsuario.USER);
        usuario.setAtivo(dto.getAtivo() != null ? dto.getAtivo() : true);
        return usuarioRepository.save(usuario);
    }

    public Usuario atualizar(Long id, UsuarioFormDTO dto, String usernameAtual) {
        Usuario existente = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));

        String username = dto.getUsername().trim().toLowerCase();
        String email = dto.getEmail().trim().toLowerCase();

        usuarioRepository.findByUsernameIgnoreCase(username)
                .filter(u -> !u.getId().equals(id))
                .ifPresent(u -> {
                    throw new IllegalArgumentException("Já existe outro usuário com o login '" + username + "'.");
                });

        usuarioRepository.findByEmailIgnoreCase(email)
                .filter(u -> !u.getId().equals(id))
                .ifPresent(u -> {
                    throw new IllegalArgumentException("Já existe outro usuário com o e-mail '" + email + "'.");
                });

        PerfilUsuario novoPerfil = dto.getPerfil() != null ? dto.getPerfil() : PerfilUsuario.USER;
        boolean novoAtivo = Boolean.TRUE.equals(dto.getAtivo());

        if (existente.getPerfil() == PerfilUsuario.ADMIN && Boolean.TRUE.equals(existente.getAtivo())) {
            boolean removendoPrivilegioAdmin = (novoPerfil != PerfilUsuario.ADMIN) || !novoAtivo;
            if (removendoPrivilegioAdmin && usuarioRepository.countByPerfilAndAtivoTrue(PerfilUsuario.ADMIN) <= 1) {
                throw new IllegalArgumentException("Não é possível remover ou desativar o último administrador ativo do sistema.");
            }
        }

        if (existente.getUsername().equalsIgnoreCase(usernameAtual) && !novoAtivo) {
            throw new IllegalArgumentException("Você não pode desativar sua própria conta enquanto está autenticado.");
        }

        existente.setNomeCompleto(dto.getNomeCompleto().trim());
        existente.setUsername(username);
        existente.setEmail(email);
        existente.setPerfil(novoPerfil);
        existente.setAtivo(novoAtivo);

        if (dto.getSenha() != null && !dto.getSenha().isBlank()) {
            if (dto.getSenha().trim().length() < 6) {
                throw new IllegalArgumentException("A nova senha deve ter no mínimo 6 caracteres.");
            }
            existente.setSenha(passwordEncoder.encode(dto.getSenha()));
        }

        return usuarioRepository.save(existente);
    }

    public void alternarStatus(Long id, String usernameAtual) {
        Usuario existente = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));

        if (existente.getUsername().equalsIgnoreCase(usernameAtual)) {
            throw new IllegalArgumentException("Você não pode alterar o status da sua própria conta.");
        }

        boolean novoStatus = !Boolean.TRUE.equals(existente.getAtivo());
        if (!novoStatus && existente.getPerfil() == PerfilUsuario.ADMIN
                && usuarioRepository.countByPerfilAndAtivoTrue(PerfilUsuario.ADMIN) <= 1) {
            throw new IllegalArgumentException("Não é possível desativar o último administrador ativo.");
        }

        existente.setAtivo(novoStatus);
        usuarioRepository.save(existente);
    }

    public void excluir(Long id, String usernameAtual) {
        Usuario existente = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));

        if (existente.getUsername().equalsIgnoreCase(usernameAtual)) {
            throw new IllegalArgumentException("Você não pode excluir sua própria conta enquanto está autenticado.");
        }

        if (existente.getPerfil() == PerfilUsuario.ADMIN && Boolean.TRUE.equals(existente.getAtivo())
                && usuarioRepository.countByPerfilAndAtivoTrue(PerfilUsuario.ADMIN) <= 1) {
            throw new IllegalArgumentException("Não é possível excluir o último administrador ativo do sistema.");
        }

        usuarioRepository.delete(existente);
    }

    public Usuario atualizarPerfil(String username, PerfilFormDTO dto) {
        Usuario usuario = usuarioRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new IllegalArgumentException("Usuário autenticado não encontrado."));

        String email = dto.getEmail().trim().toLowerCase();
        usuarioRepository.findByEmailIgnoreCase(email)
                .filter(u -> !u.getId().equals(usuario.getId()))
                .ifPresent(u -> {
                    throw new IllegalArgumentException("O e-mail informado já está em uso por outro usuário.");
                });

        usuario.setNomeCompleto(dto.getNomeCompleto().trim());
        usuario.setEmail(email);
        return usuarioRepository.save(usuario);
    }

    public void alterarSenha(String username, AlterarSenhaDTO dto) {
        Usuario usuario = usuarioRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new IllegalArgumentException("Usuário autenticado não encontrado."));

        if (!passwordEncoder.matches(dto.getSenhaAtual(), usuario.getSenha())) {
            throw new IllegalArgumentException("A senha atual informada está incorreta.");
        }

        if (!dto.getNovaSenha().equals(dto.getConfirmacaoSenha())) {
            throw new IllegalArgumentException("A confirmação da nova senha não confere.");
        }

        if (dto.getNovaSenha().length() < 6) {
            throw new IllegalArgumentException("A nova senha deve ter no mínimo 6 caracteres.");
        }

        usuario.setSenha(passwordEncoder.encode(dto.getNovaSenha()));
        usuarioRepository.save(usuario);
    }

    public UsuarioFormDTO converterParaFormDTO(Usuario usuario) {
        UsuarioFormDTO dto = new UsuarioFormDTO();
        dto.setId(usuario.getId());
        dto.setNomeCompleto(usuario.getNomeCompleto());
        dto.setUsername(usuario.getUsername());
        dto.setEmail(usuario.getEmail());
        dto.setPerfil(usuario.getPerfil());
        dto.setAtivo(usuario.getAtivo());
        return dto;
    }
}
