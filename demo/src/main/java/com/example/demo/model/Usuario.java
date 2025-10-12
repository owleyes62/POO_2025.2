package com.example.demo.model;


import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nome_usuario", unique = true, nullable = false, length = 50)
    private String nomeUsuario;

    @Column(unique = true, nullable = false, length = 100)
    private String email;

    @Column(nullable = false)
    private String senha;

    @Column(name = "xp_total", nullable = false)
    private Integer xpTotal = 0;

    @Column(name = "nivel_atual", nullable = false)
    private Integer nivelAtual = 1;

    @Column(name = "codigo_convite", unique = true, nullable = false, length = 20)
    private String codigoConvite;

    @Column(name = "foto_perfil", length = 500)
    private String fotoPerfil;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Gera código de convite automaticamente antes de salvar
    @PrePersist
    public void prePersist() {
        if (this.codigoConvite == null || this.codigoConvite.isEmpty()) {
            this.codigoConvite = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }
        if (this.xpTotal == null) {
            this.xpTotal = 0;
        }
        if (this.nivelAtual == null) {
            this.nivelAtual = 1;
        }
    }
}
