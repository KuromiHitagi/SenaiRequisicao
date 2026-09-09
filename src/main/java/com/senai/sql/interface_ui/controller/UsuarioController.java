package com.senai.sql.interface_ui.controller;

import com.senai.sql.application.dto.UsuarioRequestDTO;
import com.senai.sql.application.dto.UsuarioResponseDTO;
import com.senai.sql.application.service.UsuarioService;
import com.senai.sql.domain.entity.Usuario;
import com.senai.sql.domain.repository.UsuarioRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "http://localhost:63342")
@RequiredArgsConstructor
@RequestMapping("/user")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final UsuarioRepository usuarioRepository;

    @GetMapping("/listar")
    public List<UsuarioResponseDTO> listarUsuarios() {
        return usuarioService.findAll();
    }

    @GetMapping("/listar/page")
    public Page<UsuarioResponseDTO> listarUsuariosPage(Pageable pageable) {
        return usuarioService.findAllPage(pageable);
    }

    @GetMapping("/listar/{id}")
    public UsuarioResponseDTO buscarUsuario(@PathVariable UUID id) {
        return usuarioService.findById(id);
    }

    @PostMapping("/register")
    public ResponseEntity<UsuarioResponseDTO> cadastrarUsuario(@Valid @RequestBody UsuarioRequestDTO usuarioRequestDTO) {
        UsuarioResponseDTO usuarioSalvo = usuarioService.save(usuarioRequestDTO);
        return ResponseEntity.created(URI.create("/abu/" + usuarioSalvo.id())).body(usuarioSalvo);
    }

    @PutMapping("/change/{id}")
    public ResponseEntity<UsuarioResponseDTO> atualizarUsuario(@PathVariable UUID id, @Valid @RequestBody UsuarioRequestDTO usuarioRequestDTO) {
        return ResponseEntity.ok(usuarioService.update(id, usuarioRequestDTO));
    }

    @PatchMapping("/parcial-change/{id}")
    public UsuarioResponseDTO atualizarParcial(@PathVariable UUID id, @Valid @RequestBody UsuarioRequestDTO usuarioRequestDTO) {
        return usuarioService.parcialUpdate(id, usuarioRequestDTO);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> apagarUsuario(@PathVariable UUID id) {
        usuarioService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
