package com.exemplo.vulnerablelab.controller;

import com.exemplo.vulnerablelab.dto.UserRequestDTO;
import com.exemplo.vulnerablelab.dto.UserResponseDTO;
import com.exemplo.vulnerablelab.model.User;
import com.exemplo.vulnerablelab.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/cadastro")
    public ResponseEntity<UserResponseDTO> cadastrar(@Valid @RequestBody UserRequestDTO dto) {
        // Converte o DTO recebido para a Entidade interna
        User novoUsuario = new User();
        novoUsuario.setNome(dto.getNome());
        novoUsuario.setEmail(dto.getEmail());
        novoUsuario.setSenha(dto.getSenha());

        // Salva com a senha criptografada via Service
        User usuarioSalvo = userService.cadastrarUsuario(novoUsuario);

        // Transforma o resultado no DTO de resposta limpo (Sem Senha)
        UserResponseDTO resposta = new UserResponseDTO(
            usuarioSalvo.getId(), 
            usuarioSalvo.getNome(), 
            usuarioSalvo.getEmail()
        );

        return ResponseEntity.ok(resposta);
    }
}