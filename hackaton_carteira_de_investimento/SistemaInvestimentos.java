package br.com.devsdoagi.hackaton_carteira_de_investimento;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SistemaInvestimentos {
    // Atributos
    private Map<String, Cliente> clientes; // chave = CPF

    public SistemaInvestimentos() {
        clientes = new HashMap<>();
    }

    // Métodos sugeridos
    public void cadastrarCliente(Cliente cliente) {
        if (clientes.containsKey(cliente.getCpf())){
            System.out.println("❌ Cliente já cadastrado.");
        }else{
            clientes.put(cliente.getCpf(), cliente);
            System.out.println("✅ Cliente cadastrado com sucesso.");
        }
    }

    public Cliente buscarCliente(String cpf) {
        Cliente cliente = clientes.get(cpf);

        if (cliente == null) {
            System.out.println("❌ Cliente não encontrado");
            return null;
        }

        return cliente;
    }

    public void adicionarInvestimento(String cpf, Investimento inv) {
        Cliente cliente = buscarCliente(cpf);

        if (cliente == null) {
            System.out.println("⚠ Não foi possível adicionar investimento, cliente inexistente.");
            return;
        }

        cliente.adicionarInvestimento(inv);
        System.out.println("✅ Investimento adicionado com sucesso para " + cliente.getNome());
    }


    public List<Investimento> listarInvestimentos(String cpf) {
        Cliente cliente = buscarCliente(cpf);

        if (cliente == null){
            System.out.println("❌ Cliente não encontrado");
            return null;
        }

        return cliente.getInvestimentos();
    }

    public void relatorioGeral() {
        for (Cliente cliente : clientes.values()) {
            System.out.println("Cliente: " + cliente.getNome());
            System.out.println("CPF: " + cliente.getCpf());
            System.out.println("E-mail: " + cliente.getEmail());
            System.out.println("Investimentos: " + listarInvestimentos(cliente.getCpf()));
            System.out.println("Total investido: " + cliente.getTotalInvestido());
            System.out.println("================================================");
            System.out.println("\n");
        }
    }
}