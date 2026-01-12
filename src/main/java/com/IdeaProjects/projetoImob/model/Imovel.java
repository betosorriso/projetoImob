package com.IdeaProjects.projetoImob.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Data // O Lombok já cria os Getters, Setters e toString() pra você
@NoArgsConstructor // Cria o construtor vazio obrigatório
@AllArgsConstructor // Cria o construtor com todos os itens
@Entity
public class Imovel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // O ID fica limpo, sem anotações de relacionamento

    private String logradouro;
    private String bairro;
    private BigDecimal valorAluguel;
    private Integer metragens;
    private Integer quartos;
    private boolean disponivel;

    // AQUI É O LUGAR CERTO!
    // Dizemos: "Muitos imóveis têm Um proprietário"
    @ManyToOne
    @JoinColumn(name = "cliente_id") // Cria a coluna 'cliente_id' na tabela Imovel
    private Cliente proprietario;
}
