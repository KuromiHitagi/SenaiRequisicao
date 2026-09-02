package com.senai.sql.application.service;

import com.senai.sql.domain.entity.Usuario;
import com.senai.sql.domain.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class UsuarioService {
    final UsuarioRepository usuarioRepository;

    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    public Usuario findById(UUID id) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);

        if (usuarioOpt.isPresent()) {
            return usuarioOpt.get();
        } else {
            throw new RuntimeException("User not found");
        }
    }

    public Usuario save(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Usuario update(UUID id, Usuario usuario) {
        Usuario usuarioExistente = findById(id);

        usuarioExistente.setNome(usuario.getNome());
        usuarioExistente.setCpf(usuario.getCpf());
        usuarioExistente.setEmail(usuario.getEmail());

        return usuarioRepository.save(usuarioExistente);
    }

    public Usuario parcialUpdate(UUID id, Usuario usuario) {
        Usuario usuarioExistente = findById(id);

        if (usuario.getNome() != null && usuario.getNome().isBlank()) {
            usuarioExistente.setNome(usuario.getNome());
        }
        if (usuario.getCpf() != null && usuario.getCpf().isBlank()) {
            usuarioExistente.setCpf(usuario.getCpf());
        }
        if (usuario.getEmail() != null && usuario.getEmail().isBlank()) {
            usuarioExistente.setEmail(usuario.getEmail());
        }

        return usuarioRepository.save(usuarioExistente);
    }

    public void delete(UUID id) {
        usuarioRepository.delete(findById(id));
    }


}
