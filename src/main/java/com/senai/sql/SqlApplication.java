package com.senai.sql;

import com.senai.sql.usuario.Usuario;
import com.senai.sql.usuario.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.UUID;

@SpringBootApplication
public class SqlApplication {

    public static void main(String[] args) {
        SpringApplication.run(SqlApplication.class, args);
    }

//    @Bean
//    public CommandLineRunner inicializarDados(UsuarioRepository repository) {
//        return args -> {
//            // Cria um UUID fixo que NUNCA vai mudar nos seus testes
//            UUID idFixo = UUID.fromString("8035cb63-d39c-4687-b09e-2ed0652280da");
//
//            // Verifica se o usuário já existe para não duplicar se reiniciar sem apagar
//            if (!repository.existsById(idFixo)) {
//                Usuario teste = new Usuario();
//                teste.setId(idFixo); // Força o banco a usar esse ID fixo
//                teste.setNome("Nicolas Freitas Souza");
//                teste.setCpf("123.456.789-12");
//                teste.setEmail("nick.freitas@gmail.com");
//
//                repository.save(teste);
//                System.out.println(">>> Usuário de teste criado com ID FIXO: " + idFixo);
//            }
//        };
//    }
}
