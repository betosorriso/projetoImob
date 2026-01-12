package com.IdeaProjects.projetoImob.controller;

import com.IdeaProjects.projetoImob.model.Cliente;
import com.IdeaProjects.projetoImob.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    // 1. Listar Clientes
    @GetMapping("/clientes")
    public String listarClientes(Model model) {
        model.addAttribute("listaClientes", clienteRepository.findAll());
        return "tabela-clientes";
    }

    // 2. Novo Cliente (Formulário)
    @GetMapping("/clientes/novo")
    public String exibirFormulario(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "formulario-cliente";
    }

    // 3. Editar Cliente
    @GetMapping("/clientes/editar/{id}")
    public String editarCliente(@PathVariable Long id, Model model) {
        Cliente cliente = clienteRepository.findById(id).get();
        model.addAttribute("cliente", cliente);
        return "formulario-cliente";
    }

    // 4. Salvar
    @PostMapping("/clientes/salvar")
    public String salvarCliente(Cliente cliente) {
        clienteRepository.save(cliente);
        return "redirect:/clientes";
    }

    // 5. Excluir
    @GetMapping("/clientes/remover/{id}")
    public String removerCliente(@PathVariable Long id) {
        clienteRepository.deleteById(id);
        return "redirect:/clientes";
    }
}