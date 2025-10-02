package com.exemplo.api.controller;

import com.exemplo.api.model.Estudante;
import com.exemplo.api.service.EstudanteManager;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estudantes")
public class EstudanteController {

  private final EstudanteManager estudanteManager;

  public EstudanteController(EstudanteManager estudanteManager) {
    this.estudanteManager = estudanteManager;
  }

  @GetMapping
  public List<Estudante> obterTodos() {
    return estudanteManager.obterTodos();
  }

  @GetMapping("/{id}")
  public Estudante localizarPorId(@PathVariable Long id) {
    return estudanteManager.localizarPorId(id);
  }

  @PostMapping
  public Estudante incluir(@RequestBody Estudante estudante) {
    return estudanteManager.incluir(estudante);
  }

  @PutMapping("/{id}")
  public Estudante modificar(@PathVariable Long id, @RequestBody Estudante estudante) {
    return estudanteManager.modificar(id, estudante);
  }

  @DeleteMapping("/{id}")
  public void excluir(@PathVariable Long id) {
    estudanteManager.excluir(id);
  }
}
