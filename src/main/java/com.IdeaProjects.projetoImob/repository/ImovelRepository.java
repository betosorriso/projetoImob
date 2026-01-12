package com.IdeaProjects.projetoImob.repository;

import com.IdeaProjects.projetoImob.model.Imovel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ImovelRepository extends JpaRepository<Imovel, Long> {

    // Query Methods (O Spring cria o SQL baseado no nome do método!)

    // SQL gerado: SELECT * FROM imovel WHERE disponivel = true
    List<Imovel> findByDisponivelTrue();

    // SQL gerado: SELECT * FROM imovel WHERE valor_aluguel <= ?
    // Use BigDecimal pois foi o tipo que definimos no Model
    // List<Imovel> findByValorAluguelLessThanEqual(BigDecimal valor);
}