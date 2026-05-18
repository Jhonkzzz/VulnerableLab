package com.exemplo.vulnerablelab.repository;

import com.exemplo.vulnerablelab.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Método automático do Spring Data (Seguro contra SQL Injection)
    Optional<User> findByEmail(String email);

    // Se precisar usar query manual por exigência do lab, use parâmetros nomeados (:nome):
    @Query("SELECT u FROM User u WHERE u.nome = :nome")
    Optional<User> buscarPorNomeSeguro(@Param("nome") String nome);
}