package com.senai.sql.usuario;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UsuarioController {
    ArrayList<Usuario> usuarios = new ArrayList<>();

    @GetMapping("/listar")
    public ArrayList<Usuario> listarUsuarios() {
        return usuarios;
    }

    @GetMapping("/listar/{id}")
    public Usuario listarUsuariosEspecifico(@PathVariable int id) {
        return usuarios.get(id);
    }

    @PostMapping("/register")
    public Usuario cadastrarUsuario(@RequestBody Usuario usuario) {
        usuarios.add(usuario);
        return usuarios.getLast();
    }

    @PutMapping("/change/{id}")
    public Usuario atualizarUsuario(@PathVariable int id, @RequestBody Usuario usuario) {
        Usuario usuarioAtualizado = usuarios.get(id);

        usuarioAtualizado.setNome(usuario.getNome());
        usuarioAtualizado.setCpf(usuario.getCpf());
        usuarioAtualizado.setEmail(usuario.getEmail());

        return usuarioAtualizado;
    }

    @DeleteMapping("/delete/{id}")
    public String apagarUsuario(@PathVariable int id) {
        usuarios.remove(id);

        return "Morto com sucesso...";
    }
}
