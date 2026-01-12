package com.IdeaProjects.projetoImob.repository;

import com.IdeaProjects.projetoImob.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // Só de estender JpaRepository, você já ganhou:
    // .save(), .findAll(), .delete(), .findById()... sem digitar uma linha de código!
}