package com.exemplo.api.model;

public class Estudante {

  private Long id;
  private String nomeCompleto;
  private String formacao;

  public Estudante(Long id, String nomeCompleto, String formacao) {
    this.id = id;
    this.nomeCompleto = nomeCompleto;
    this.formacao = formacao;
  }

  public Long getId() {
    return id;
  }

  public Long setId(Long id) {
    this.id = id;
    return this.id;
  }

  public String getNomeCompleto() {
    return nomeCompleto;
  }

  public String setNomeCompleto(String nomeCompleto) {
    this.nomeCompleto = nomeCompleto;
    return this.nomeCompleto;
  }

  public String getFormacao() {
    return formacao;
  }

  public String setFormacao(String formacao) {
    this.formacao = formacao;
    return this.formacao;
  }

}
