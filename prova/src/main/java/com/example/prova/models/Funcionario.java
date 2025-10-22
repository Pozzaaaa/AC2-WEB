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

@Entity
@Data 
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;
    private String nome;

    @ManyToMany(mappedBy = "funcionarios") //um funcionario pode participar de muitos projetos e um projeto pode ter muitos funcionarios
    private List<Projeto> projetos; // Lista de projetos associados ao funcionário

    @ManyToOne  // muitos funcionarios pertencem a um setor
    @JoinColumn(name = "setor_id") // Chave estrangeira para Setor
    private Setor setor;

}
