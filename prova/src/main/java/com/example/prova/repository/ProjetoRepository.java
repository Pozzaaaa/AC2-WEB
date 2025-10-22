
package com.example.prova.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.prova.Models.Projeto;
import java.util.List;
import java.util.Optional;

import LocalDate;





public interface ProjetoRepository extends JpaRepository<Projeto, Integer> {
    // Aqui você pode adicionar métodos de consulta personalizados, se necessário

    Optional<Projeto> findById(Integer id); //

    List<Projeto> findByDataInicioBProjetos(LocalDate dataInicio, LocalDate dataFim);


}