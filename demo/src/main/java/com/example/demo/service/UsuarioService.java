package com.example.demo.service;


import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    // Cria novo usuário validando duplicidade de nome e email
    @Transactional
    public Usuario criarUsuario(Usuario usuario) {
        if (usuarioRepository.existsByNomeUsuario(usuario.getNomeUsuario())) {
            throw new IllegalArgumentException("Nome de usuário já existe");
        }
        
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado");
        }
        
        return usuarioRepository.save(usuario);
    }
    
    // Retorna todos os usuários cadastrados
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
    
    // Busca usuário por ID ou lança exceção se não encontrar
    public Usuario buscarPorId(UUID id) {
        return usuarioRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
    }
    
    // Busca usuário por nome de usuário ou lança exceção
    public Usuario buscarPorNomeUsuario(String nomeUsuario) {
        return usuarioRepository.findByNomeUsuario(nomeUsuario)
            .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
    }
    
    // Busca usuário por código de convite ou lança exceção
    public Usuario buscarPorCodigoConvite(String codigoConvite) {
        return usuarioRepository.findByCodigoConvite(codigoConvite)
            .orElseThrow(() -> new IllegalArgumentException("Código de convite inválido"));
    }
    
    // Atualiza dados do usuário (nome e foto de perfil)
    @Transactional
    public Usuario atualizarUsuario(UUID id, Usuario usuarioAtualizado) {
        Usuario usuario = buscarPorId(id);
        
        if (usuarioAtualizado.getNomeUsuario() != null) {
            usuario.setNomeUsuario(usuarioAtualizado.getNomeUsuario());
        }
        
        if (usuarioAtualizado.getFotoPerfil() != null) {
            usuario.setFotoPerfil(usuarioAtualizado.getFotoPerfil());
        }
        
        return usuarioRepository.save(usuario);
    }
    
    // Adiciona XP ao usuário e recalcula o nível (100 XP por nível)
    @Transactional
    public Usuario adicionarXp(UUID id, int xp) {
        Usuario usuario = buscarPorId(id);
        usuario.setXpTotal(usuario.getXpTotal() + xp);
        
        // Recalcula nível (100 XP por nível)
        usuario.setNivelAtual((usuario.getXpTotal() / 100) + 1);
        
        return usuarioRepository.save(usuario);
    }
    
    // Deleta usuário por ID verificando se existe
    @Transactional
    public void deletarUsuario(UUID id) {
        if (!usuarioRepository.existsById(id)) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }
        
        usuarioRepository.deleteById(id);
    }
}