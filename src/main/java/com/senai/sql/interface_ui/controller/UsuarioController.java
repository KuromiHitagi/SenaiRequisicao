package com.senai.sql.interface_ui.controller;

import com.senai.sql.application.service.UsuarioService;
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

    private final UsuarioService usuarioService;
    private final UsuarioRepository usuarioRepository;

    @GetMapping("/listar")
    public List<Usuario> listarUsuarios() {
        return usuarioService.findAll();
    }

    @GetMapping("/listar/{id}")
    public Usuario buscarUsuario(@PathVariable UUID id) {
        return usuarioService.findById(id);
    }

    @PostMapping("/register")
    public Usuario cadastrarUsuario(@Valid @RequestBody Usuario usuario) {
        return usuarioService.save(usuario);
    }

    @PutMapping("/change/{id}")
    public Usuario atualizarUsuario(@PathVariable UUID id, @RequestBody Usuario usuario) {
        return usuarioService.update(id, usuario);
    }

    @PatchMapping("/parcial-change/{id}")
    public Usuario atualizarParcial(@PathVariable UUID id, @RequestBody Usuario usuario) {
        return usuarioService.parcialUpdate(id, usuario);
    }

    @DeleteMapping("/delete/{id}")
    public String apagarUsuario(@PathVariable UUID id) {
        usuarioService.delete(id);

        return "Morto com sucesso...";
    }
}
