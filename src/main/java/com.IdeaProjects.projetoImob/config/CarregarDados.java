package com.IdeaProjects.projetoImob.config;

import com.IdeaProjects.projetoImob.model.Cliente;
import com.IdeaProjects.projetoImob.model.Imovel;
import com.IdeaProjects.projetoImob.repository.ClienteRepository;
import com.IdeaProjects.projetoImob.repository.ImovelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration // Diz ao Spring: "Isso é uma classe de configuração"
public class CarregarDados implements CommandLineRunner {

    // INJEÇÃO DE DEPENDÊNCIA
    // Estamos pedindo ao Spring as ferramentas para salvar no banco
    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ImovelRepository imovelRepository;

    @Override
    public void run(String... args) throws Exception {

        // Vamos checar se o banco já está vazio para não duplicar dados
        if (clienteRepository.count() == 0) {

            // 1. Criar um Cliente
            Cliente c1 = new Cliente();
            c1.setNome("João Silva");
            c1.setCpf("123.456.789-00");
            c1.setEmail("joao@email.com");
            c1.setTelefone("(11) 99999-9999");
            c1.setTipo("INQUILINO");

            // SALVAR NO BANCO (A mágica do Repository)
            clienteRepository.save(c1);
            System.out.println("Cliente cadastrado com sucesso!");

            // 2. Criar um Imóvel
            Imovel i1 = new Imovel();
            i1.setLogradouro("Av. Paulista, 1000");
            i1.setBairro("Bela Vista");
            i1.setValorAluguel(new BigDecimal("2500.00")); // BigDecimal exige aspas
            i1.setQuartos(2);
            i1.setMetragens(75);
            i1.setDisponivel(true);

            imovelRepository.save(i1);
            System.out.println("Imóvel cadastrado com sucesso!");
        }
    }
}