package com.autobots.automanager.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.autobots.automanager.entidades.Usuario;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface RepositorioUsuario extends JpaRepository<Usuario, Long> {
    Usuario findByCredencial_NomeUsuario(String nomeUsuario);

    @Query("SELECT u.id FROM Usuario u WHERE u.credencial.nomeUsuario = :nome")
    Long findIdByCredencial_NomeUsuario(@Param("nome") String nome);
}