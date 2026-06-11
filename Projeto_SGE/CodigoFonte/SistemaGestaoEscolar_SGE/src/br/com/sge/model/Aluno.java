package br.com.sge.model;

public class Aluno {

    private String nome;
    private String cpf;
    private String dataNascimento;
    private String telefone;
    private String nomeResponsaveis;
    private int turmaId;

    public Aluno() {}

    // Nome
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // CPF
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // Data de nascimento
    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    // Telefone
    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    // Responsáveis
    public String getNomeResponsaveis() {
        return nomeResponsaveis;
    }

    public void setNomeResponsaveis(String nomeResponsaveis) {
        this.nomeResponsaveis = nomeResponsaveis;
    }

    // Turma
    public int getTurmaId() {
        return turmaId;
    }

    public void setTurmaId(int turmaId) {
        this.turmaId = turmaId;
    }
}