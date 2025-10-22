package com.example.prova.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {
    private ProjetoService projetoService;

    public FuncionarioController(ProjetoService projetoService) {
        this.projetoService = projetoService;
    }

    @PostMapping()
    public void adicionarFuncionario(@RequestBody FuncionarioDTO funcionarioDTO) {
        projetoService.adicionarFuncionario(funcionarioDTO);
    }

    @GetMapping("/{id}/projetos")
    public List<DadosProjetoDTO> buscarProjetos(@PathVariable Integer id) {
        return projetoService.buscarProjetos(id);
    }


}
