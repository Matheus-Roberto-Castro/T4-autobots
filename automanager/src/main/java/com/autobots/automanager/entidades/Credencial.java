package com.autobots.automanager.entidades;
import java.io.Serializable;
import javax.persistence.*;

import lombok.Data;

@SuppressWarnings("serial")
@Data
@Entity
public class Credencial implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nomeUsuario;

    @Column(nullable = false)
    private String senha;
}