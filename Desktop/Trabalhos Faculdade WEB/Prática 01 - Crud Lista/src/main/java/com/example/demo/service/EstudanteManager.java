package com.exemplo.api.service;

import com.exemplo.api.model.Estudante;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;

@Service
public class EstudanteManager {

  private List<Estudante> estudantes = new ArrayList<>();
  private Long sequenciaId = 1L;

  // Retorna todos os registros
  public List<Estudante> obterTodos() {
    return estudantes;
  }

  // Busca um estudante pelo ID
  public Estudante localizarPorId(Long id) {
    return estudantes.stream()
        .filter(estudante -> estudante.getId().equals(id))
        .findFirst()
        .orElse(null);
  }

  // Adiciona um novo estudante
  public Estudante incluir(Estudante estudante) {
    estudante.setId(sequenciaId++);
    estudantes.add(estudante);
    return estudante;
  }

  // Atualiza informações de um estudante
  public Estudante modificar(Long id, Estudante dadosAtualizados) {
    Estudante existente = localizarPorId(id);
    if (existente != null) {
      existente.setNomeCompleto(dadosAtualizados.getNomeCompleto());
      existente.setFormacao(dadosAtualizados.getFormacao());
      return existente;
    }
    return null;
  }

  // Remove um estudante
  public boolean excluir(Long id) {
    return estudantes.removeIf(estudante -> estudante.getId().equals(id));
  }
}
