package projeto;

import java.util.Date;

public class usuario {
    private String nome;
    private String CPF;
    private Date dataDeNascimento;

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCPF() { return CPF; }
    public void setCPF(String CPF) { this.CPF = CPF; }

    public Date getDataDeNascimento() { return dataDeNascimento; }
    public void setDataDeNascimento(Date dataDeNascimento) { this.dataDeNascimento = dataDeNascimento; }
}
