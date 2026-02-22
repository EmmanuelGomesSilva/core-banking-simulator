package com.emmanuel.bancoapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nome", length = 150, nullable = false)
    private String nome;

    @Column(unique = true, nullable = false, length = 11)
    private String cpf;

    @Column(unique = true, nullable = false, length = 150)
    private String email;

    @PrePersist
    @PreUpdate
    public void  normalizar(){
        if (cpf != null){
           this.cpf = this.cpf.replaceAll("[^0-9]", "");
        }
        if (email != null){
            this.email = this.email.toLowerCase();
        }
    }


}
