package com.senai.sql.interface_ui.controller;

import com.senai.sql.domain.entity.Usuario;
import com.senai.sql.domain.repository.UsuarioRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "http://localhost:63342")
@RequiredArgsConstructor
@RequestMapping("/user")
public class UsuarioController {
    final UsuarioRepository usuarioRepository;

    @GetMapping("/listar")
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @GetMapping("/listar/{id}")
    public Usuario buscarUsuario(@PathVariable UUID id) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);

        if(usuarioOpt.isPresent()) {
            return usuarioOpt.get();
        } else{
            throw new RuntimeException("User not found");
        }
    }

    @PostMapping("/register")
    public Usuario cadastrarUsuario(@Valid @RequestBody Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @PutMapping("/change/{id}")
    public Usuario atualizarUsuario(@PathVariable UUID id, @RequestBody Usuario usuario) {
        Usuario usuarioExistente = buscarUsuario(id);

        usuarioExistente.setNome(usuario.getNome());
        usuarioExistente.setCpf(usuario.getCpf());
        usuarioExistente.setEmail(usuario.getEmail());

        return usuarioRepository.save(usuarioExistente);
    }

    @PatchMapping("/parcial-change/{id}")
    public Usuario atualizarParcial(@PathVariable UUID id, @RequestBody Usuario usuario) {
        Usuario usuarioExistente = buscarUsuario(id);

        if(usuario.getNome() != null && usuario.getNome().isBlank()) {
            usuarioExistente.setNome(usuario.getNome());
        }
        if(usuario.getCpf() != null && usuario.getCpf().isBlank()) {
            usuarioExistente.setCpf(usuario.getCpf());
        }
        if(usuario.getEmail() != null && usuario.getEmail().isBlank()) {
            usuarioExistente.setEmail(usuario.getEmail());
        }

        return usuarioRepository.save(usuarioExistente);
    }

    @DeleteMapping("/delete/{id}")
    public String apagarUsuario(@PathVariable UUID id) {
        usuarioRepository.deleteById(id);

        return "Morto com sucesso...";
    }
}
