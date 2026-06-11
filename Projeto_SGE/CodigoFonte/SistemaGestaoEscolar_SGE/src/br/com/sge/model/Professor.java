package br.com.sge.model;

public class Professor {
    private String nome;
    private String cpf;
    private String area;
    private String telefone;

    public Professor() {}

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
}