package com.example.prova.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.prova.Models.Funcionario;

public interface  FuncionarioRepository extends JpaRepository<Funcionario,Integer> {

    Optional<Funcionario> findById(Integer id);
}
