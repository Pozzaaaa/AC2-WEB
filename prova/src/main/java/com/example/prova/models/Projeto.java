package com.example.prova.Models;


import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDate;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Projeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    

    @ManyToMany  //um projeto pode ter muitos funcionarios e um funcionario pode participar de muitos projetos
    @JoinTable(
        name = "projeto_funcionario", // nome da tabela intermediaria
        joinColumns = @JoinColumn(name = "projeto_id"), // chave estrangeira para Projeto
        inverseJoinColumns = @JoinColumn(name = "funcionario_id") // chave estrangeira para Funcionario
    )
    private List<Funcionario> funcionarios; // Lista de funcionários associados ao projeto
    
    

    
}
