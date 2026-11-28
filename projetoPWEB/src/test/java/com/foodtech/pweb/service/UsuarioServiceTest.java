package com.foodtech.pweb.service;

import com.foodtech.pweb.dto.AlterarSenhaDTO;
import com.foodtech.pweb.dto.UsuarioFormDTO;
import com.foodtech.pweb.entity.PerfilUsuario;
import com.foodtech.pweb.entity.Usuario;
import com.foodtech.pweb.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes Unitários — UsuarioService")
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    private PasswordEncoder passwordEncoder;
    private UsuarioService usuarioService;

    @BeforeEach
    void setUp() {
        passwordEncoder = new BCryptPasswordEncoder();
        usuarioService = new UsuarioService(usuarioRepository, passwordEncoder);
    }

    @Test
    @DisplayName("Deve criar usuário criptografando a senha com BCrypt")
    void deveCriarUsuarioComSenhaCriptografada() {
        UsuarioFormDTO dto = new UsuarioFormDTO();
        dto.setNomeCompleto("Fernanda Costa");
        dto.setUsername("Fernanda.Costa");
        dto.setEmail("Fernanda@Foodtech.Local");
        dto.setSenha("Segura@123");
        dto.setPerfil(PerfilUsuario.USER);
        dto.setAtivo(true);

        when(usuarioRepository.existsByUsernameIgnoreCase("fernanda.costa")).thenReturn(false);
        when(usuarioRepository.existsByEmailIgnoreCase("fernanda@foodtech.local")).thenReturn(false);
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(inv -> inv.getArgument(0));

        Usuario salvo = usuarioService.criar(dto);

        ArgumentCaptor<Usuario> captor = ArgumentCaptor.forClass(Usuario.class);
        verify(usuarioRepository).save(captor.capture());

        assertEquals("fernanda.costa", salvo.getUsername());
        assertEquals("fernanda@foodtech.local", salvo.getEmail());
        assertNotEquals("Segura@123", salvo.getSenha());
        assertTrue(passwordEncoder.matches("Segura@123", salvo.getSenha()));
        assertEquals(PerfilUsuario.USER, salvo.getPerfil());
    }

    @Test
    @DisplayName("Deve impedir cadastro com username duplicado")
    void deveRejeitarUsernameDuplicado() {
        UsuarioFormDTO dto = new UsuarioFormDTO();
        dto.setNomeCompleto("Teste Duplicado");
        dto.setUsername("admin");
        dto.setEmail("novo@foodtech.local");
        dto.setSenha("Senha@123");

        when(usuarioRepository.existsByUsernameIgnoreCase("admin")).thenReturn(true);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> usuarioService.criar(dto));
        assertTrue(ex.getMessage().contains("login"));
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve impedir cadastro com e-mail duplicado")
    void deveRejeitarEmailDuplicado() {
        UsuarioFormDTO dto = new UsuarioFormDTO();
        dto.setNomeCompleto("Teste Email");
        dto.setUsername("novo.user");
        dto.setEmail("admin@foodtech.local");
        dto.setSenha("Senha@123");

        when(usuarioRepository.existsByUsernameIgnoreCase("novo.user")).thenReturn(false);
        when(usuarioRepository.existsByEmailIgnoreCase("admin@foodtech.local")).thenReturn(true);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> usuarioService.criar(dto));
        assertTrue(ex.getMessage().contains("e-mail"));
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve impedir exclusão da própria conta autenticada")
    void deveImpedirAutoExclusao() {
        Usuario admin = new Usuario(1L, "Admin", "admin", "admin@foodtech.local",
                passwordEncoder.encode("Admin@123"), PerfilUsuario.ADMIN, true);
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(admin));

        assertThrows(IllegalArgumentException.class, () -> usuarioService.excluir(1L, "admin"));
        verify(usuarioRepository, never()).delete(any());
    }

    @Test
    @DisplayName("Deve impedir exclusão do último administrador ativo")
    void deveImpedirExclusaoUltimoAdmin() {
        Usuario outroAdmin = new Usuario(2L, "Admin Principal", "admin.master", "master@foodtech.local",
                passwordEncoder.encode("Admin@123"), PerfilUsuario.ADMIN, true);
        when(usuarioRepository.findById(2L)).thenReturn(Optional.of(outroAdmin));
        when(usuarioRepository.countByPerfilAndAtivoTrue(PerfilUsuario.ADMIN)).thenReturn(1L);

        assertThrows(IllegalArgumentException.class, () -> usuarioService.excluir(2L, "outro.operador"));
        verify(usuarioRepository, never()).delete(any());
    }

    @Test
    @DisplayName("Deve alterar senha validando senha atual e confirmação")
    void deveAlterarSenhaCorretamente() {
        Usuario usuario = new Usuario(3L, "Usuário", "usuario", "usuario@foodtech.local",
                passwordEncoder.encode("User@123"), PerfilUsuario.USER, true);
        when(usuarioRepository.findByUsernameIgnoreCase("usuario")).thenReturn(Optional.of(usuario));
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(inv -> inv.getArgument(0));

        AlterarSenhaDTO dto = new AlterarSenhaDTO();
        dto.setSenhaAtual("User@123");
        dto.setNovaSenha("NovaSenha@456");
        dto.setConfirmacaoSenha("NovaSenha@456");

        usuarioService.alterarSenha("usuario", dto);

        assertTrue(passwordEncoder.matches("NovaSenha@456", usuario.getSenha()));
        verify(usuarioRepository).save(usuario);
    }

    @Test
    @DisplayName("Deve rejeitar alteração de senha quando senha atual estiver incorreta")
    void deveRejeitarAlteracaoSenhaAtualIncorreta() {
        Usuario usuario = new Usuario(3L, "Usuário", "usuario", "usuario@foodtech.local",
                passwordEncoder.encode("User@123"), PerfilUsuario.USER, true);
        when(usuarioRepository.findByUsernameIgnoreCase("usuario")).thenReturn(Optional.of(usuario));

        AlterarSenhaDTO dto = new AlterarSenhaDTO();
        dto.setSenhaAtual("Errada@999");
        dto.setNovaSenha("NovaSenha@456");
        dto.setConfirmacaoSenha("NovaSenha@456");

        assertThrows(IllegalArgumentException.class, () -> usuarioService.alterarSenha("usuario", dto));
        verify(usuarioRepository, never()).save(any());
    }
}
