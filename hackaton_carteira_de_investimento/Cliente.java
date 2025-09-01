package br.com.devsdoagi.hackaton_carteira_de_investimento;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Cliente {
    private String nome;
    private String cpf;
    private String email;
    private List<Investimento> investimentos = new ArrayList<>();

    public Cliente(String nome, String cpf, String email){
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(cpf, cliente.cpf);
    }
    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }
    public void adicionarInvestimento(Investimento inv){
        investimentos.add(inv);
    }
    public List<Investimento> getInvestimentos() {
        return investimentos;
    }
    public double getTotalInvestido(){
        double total = 0;
        for (Investimento i : investimentos) {
            total += i.getValor();
        }
        return total;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setInvestimentos(List<Investimento> investimentos) {
        this.investimentos = investimentos;
    }
}