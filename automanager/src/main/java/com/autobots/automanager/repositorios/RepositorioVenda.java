package com.autobots.automanager.repositorios;

import com.autobots.automanager.entidades.Venda;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioVenda  extends JpaRepository<Venda, Long> {
}