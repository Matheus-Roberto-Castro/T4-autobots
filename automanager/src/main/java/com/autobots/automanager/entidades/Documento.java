package com.autobots.automanager.entidades;

import com.autobots.automanager.enumeracoes.TipoDocumento;
import lombok.Data;

import javax.persistence.*;
import java.time.LocalDate;

@Data
@Entity
public class Documento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private TipoDocumento tipo;
    @Column(nullable = false)
    private LocalDate dataEmissao;
    @Column(unique = true, nullable = false)
    private String numero;
}
