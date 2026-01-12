package com.IdeaProjects.projetoImob.controller;

import com.IdeaProjects.projetoImob.model.Imovel;
import com.IdeaProjects.projetoImob.repository.ClienteRepository;
import com.IdeaProjects.projetoImob.repository.ImovelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller // Atenção: Não use @RestController aqui, use @Controller pois vamos devolver HTML
public class ImovelController {

    @Autowired
    private ImovelRepository imovelRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping("/imoveis") // Define a URL: http://localhost:8080/imoveis
    public String listarImoveis(Model model) {
        // 1. Busca a lista no banco
        // 2. "Cola" essa lista no modelo para o HTML usar
        model.addAttribute("listaImoveis", imovelRepository.findAll());

        // 3. Retorna o nome do arquivo HTML (sem o .html)
        return "tabela-imoveis";
    }

    // 1. Rota para ABRIR a página do formulário (GET)
    @GetMapping("/imoveis/novo")
    public String exibirFormulario(Model model) {
        // Passamos um objeto vazio para o formulário preencher
        model.addAttribute("imovel", new Imovel());
        model.addAttribute("listaClientes", clienteRepository.findAll());
        return "formulario-imovel";
    }
    // 4. Rota para DELETAR um imóvel
    // O {id} é uma variável que vem na URL (Ex: /imoveis/remover/5)
    @GetMapping("/imoveis/remover/{id}")
    public String removerImovel(@PathVariable Long id) {

        imovelRepository.deleteById(id); // Apaga do banco

        return "redirect:/imoveis"; // Volta para a tabela atualizada
    }
    // 5. Rota para CARREGAR o formulário de Edição
    @GetMapping("/imoveis/editar/{id}")
    public String editarImovel(@PathVariable Long id, Model model) {
        // .findById(id) busca no banco.
        // .get() pega o objeto real de dentro da caixa "Optional"
        Imovel imovelExistente = imovelRepository.findById(id).get();
        model.addAttribute("imovel", imovelExistente); // Manda o imóvel cheio para a tela
        model.addAttribute("listaClientes", clienteRepository.findAll());
        return "formulario-imovel"; // Abre a MESMA tela de cadastro, mas agora com dados
    }

    // 2. Rota para RECEBER os dados do botão Salvar (POST)
    @PostMapping("/imoveis/salvar")
    public String salvarImovel(Imovel imovel) {
        // O Spring já montou o objeto 'imovel' com o que o usuário digitou!

        imovelRepository.save(imovel); // Salva no banco

        return "redirect:/imoveis"; // Volta para a lista atualizada
    }

}