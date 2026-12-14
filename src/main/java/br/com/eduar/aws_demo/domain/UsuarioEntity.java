package br.com.eduar.aws_demo.domain;

import jakarta.persistence.*;
import jdk.jfr.Name;

import java.util.UUID;

@Entity
@Table(name= "users")
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String nome;

    public String getNome() {
        return nome;
    }

    public void setName(String nome) {
        this.nome = nome;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}
