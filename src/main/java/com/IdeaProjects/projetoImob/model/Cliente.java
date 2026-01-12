package com.IdeaProjects.projetoImob.model; // Confira se o pacote bate com sua pasta

// Importa as anotações do Banco de Dados

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Gera Getters, Setters, ToString, HashCode...
@NoArgsConstructor
@AllArgsConstructor
@Entity // Cria a tabela "cliente" no banco


public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    @Column(unique = true) // Regra de Banco: Não aceita dois clientes com mesmo CPF
    private String cpf;
    private String email;
    private String telefone;

    // Tipo do cliente: Poderíamos usar Enum, mas vamos simplificar com String por enquanto
    // Opções: "PROPRIETARIO", "INQUILINO"
    private String tipo;
}