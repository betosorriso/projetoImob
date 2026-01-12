package com.IdeaProjects.projetoImob.model; // Seu pacote pode variar o nome

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
public class Imovel {

    // Atributos (O Estado do Objeto)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String logradouro;      // Rua, Avenida...
    private String bairro;
    private BigDecimal valorAluguel; // Lembra da lição do BigDecimal?
    private Integer metragens;       // int vs Integer (Wrapper)
    private Integer quartos;

    private boolean disponivel;

    // Construtor Vazio (Necessário para o Framework depois)
    public Imovel() {
    }

    // Construtor Cheio (Para criarmos objetos facilmente)
    public Imovel(String logradouro, BigDecimal valorAluguel) {
        this.logradouro = logradouro;
        this.valorAluguel = valorAluguel;
    }

    // --- MÉTODOS (O Comportamento) ---

    // Encapsulamento: Getters e Setters
    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public BigDecimal getValorAluguel() {
        return valorAluguel;
    }

    public void setValorAluguel(BigDecimal valorAluguel) {
        // Exemplo de regra de negócio simples no Setter:
        if (valorAluguel.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor do aluguel não pode ser negativo");
        }
        this.valorAluguel = valorAluguel;
    }

    // Opcional: Getters e Setters para os outros campos...
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public Integer getMetragens() {
        return metragens;
    }

    public void setMetragens(Integer metragens) {
        this.metragens = metragens;
    }

    public Integer getQuartos() {
        return quartos;
    }

    public void setQuartos(Integer quartos) {
        this.quartos = quartos;
    }
}