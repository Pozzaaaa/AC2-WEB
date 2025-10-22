package com.example.prova.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class ProjetoDTO {
    private Integer id;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String descricao;
    
}