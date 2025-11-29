package com.autobots.automanager.repositorios;

import com.autobots.automanager.entidades.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioEmpresa extends JpaRepository<Empresa, Long> {
    //public Empresa findByRazaoSocial(String nome);
}
