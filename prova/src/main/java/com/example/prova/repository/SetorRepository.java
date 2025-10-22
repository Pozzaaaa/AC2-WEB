package com.example.prova.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.prova.Models.Setor;

public interface SetorRepository extends JpaRepository<Setor, Integer> {

    List<Setor> findByAll();
    
}
