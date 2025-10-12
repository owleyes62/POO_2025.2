package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.model.Usuario;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, UUID>  {
    // Busca usuário pelo nome de usuário
    Optional<Usuario> findByNomeUsuario(String nomeUsuario);

    // Busca usuário pelo email
    Optional<Usuario> findByEmail(String email);

    // Busca usuário pelo código de convite
    Optional<Usuario> findByCodigoConvite(String codigoConvite);

    // Verifica se já existe usuário com este nome
    boolean existsByNomeUsuario(String nomeUsuario);

    // Verifica se já existe usuário com este email
    boolean existsByEmail(String email);
}
