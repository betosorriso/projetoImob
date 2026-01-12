package com.IdeaProjects.projetoImob.model; // Confira se o pacote bate com sua pasta

import jakarta.persistence.*; // Importa as anotações do Banco de Dados
import lombok.Data;

@Data // Gera Getters, Setters, ToString, HashCode...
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