package com.senai.sql.application.service;

import com.senai.sql.application.dto.UsuarioRequestDTO;
import com.senai.sql.application.dto.UsuarioResponseDTO;
import com.senai.sql.domain.entity.Usuario;
import com.senai.sql.domain.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class UsuarioService {
    final UsuarioRepository usuarioRepository;

    public List<UsuarioResponseDTO> findAll() {
        return usuarioRepository.findAll().stream().map(UsuarioResponseDTO::fromEntity).toList();
    }

    public Page<UsuarioResponseDTO> findAllPage(Pageable pageable) {
        Page<Usuario> usuarioPage = usuarioRepository.findAll(pageable);

        return usuarioPage.map(UsuarioResponseDTO::fromEntity);
    }

//    public Usuario findById(UUID id) {
//        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);
//
//        if (usuarioOpt.isPresent()) {
//            return usuarioOpt.get();
//        } else {
//            throw new RuntimeException("User not found");
//        }
//    }

    public UsuarioResponseDTO findById(UUID id) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);

        if (usuarioOpt.isPresent()) {
            return UsuarioResponseDTO.fromEntity(usuarioOpt.get());
        } else {
            throw new RuntimeException("USUÁRIO NÃO ENCONTRADO");
        }
    }

    public UsuarioResponseDTO save(UsuarioRequestDTO usuarioRequestDTO) {
        return UsuarioResponseDTO.fromEntity(usuarioRepository.save(usuarioRequestDTO.toEntity()));
    }

    public UsuarioResponseDTO update(UUID id, UsuarioRequestDTO usuarioRequestDTO) {
        Usuario usuarioExistente = usuarioRepository.findById(id).orElseThrow(
                () -> new RuntimeException("USUÁRIO NÃO ENCONTRADO")
        );

        usuarioExistente.setNome(usuarioRequestDTO.nome());
        usuarioExistente.setCpf(usuarioRequestDTO.cpf());
        usuarioExistente.setEmail(usuarioRequestDTO.email());
        usuarioExistente.setSenha(usuarioRequestDTO.senha());

        return UsuarioResponseDTO.fromEntity(usuarioRepository.save(usuarioExistente));
    }

    public UsuarioResponseDTO parcialUpdate(UUID id, UsuarioRequestDTO usuarioRequestDTO) {
        Usuario usuarioExistente = usuarioRepository.findById(id).orElseThrow(
                () -> new RuntimeException("USUÁRIO NÃO ENCONTRADO")
        );

        if (usuarioRequestDTO.nome() != null && usuarioRequestDTO.nome().isBlank()) {
            usuarioExistente.setNome(usuarioRequestDTO.nome());
        }
        if (usuarioRequestDTO.cpf() != null && usuarioRequestDTO.cpf().isBlank()) {
            usuarioExistente.setCpf(usuarioRequestDTO.cpf());
        }
        if (usuarioRequestDTO.email() != null && usuarioRequestDTO.email().isBlank()) {
            usuarioExistente.setEmail(usuarioRequestDTO.email());
        }

        return UsuarioResponseDTO.fromEntity(usuarioRepository.save(usuarioExistente));
    }

    public void delete(UUID id) {
        if(usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
        } else {
            throw new RuntimeException("USUÁRIO NÃO ENCONTRADO");
        }
    }
}