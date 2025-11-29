package com.autobots.automanager.repositorios;

import com.autobots.automanager.entidades.Servico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioServico  extends JpaRepository<Servico,Long> {
}
