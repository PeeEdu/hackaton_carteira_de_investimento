package br.com.devsdoagi.hackaton_carteira_de_investimento;

//Membros do Hackathon:
//Pedro Eduardo
//Vinícius Bavaresco
//João Menezes

import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String nome, cpf, email;
        Scanner input = new Scanner(System.in);
        SistemaInvestimentos sistemaInvestimentos = new SistemaInvestimentos();
        //Entrada dados teste
        int resposta;
        do {
            System.out.println("======== Menu =======");
            System.out.println("Digite uma das opções abaixo: ");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Adicionar investimento");
            System.out.println("3 - Listar investimentos de um cliente");
            System.out.println("4 - Relatório geral");
            System.out.println("0 - Sair");
            resposta = input.nextInt();
            input.nextLine();
            switch (resposta) {
                case 1:

                    System.out.println("Digite o nome do cliente:");
                    nome = input.nextLine();

                    do {
                        System.out.print("Digite o CPF do cliente: ");
                        cpf = input.nextLine();

                        if (cpfCheck(cpf)) {
                            System.out.println("⚠ CPF inválido, tente novamente.");
                        }
                    } while (cpfCheck(cpf));

                    System.out.print("Digite o email do cliente: ");
                    email = input.nextLine();
                    Cliente cliente = new Cliente(nome, cpf, email);
                    sistemaInvestimentos.cadastrarCliente(cliente);
                    break;
                case 2:
                    //Adicionar investimento
                    String tipoInvest = "";
                    double valorInvest;
                    int respostaMenu;

                    System.out.println("Digite qual o tipo de investimento desejado:");
                    System.out.println("1- CDB");
                    System.out.println("2- Tesouro Selic");
                    System.out.println("3- Ações");
                    System.out.println("0- Sair");
                    respostaMenu = input.nextInt();
                    switch (respostaMenu) {
                        case 0:
                            break;
                        case 1:
                            tipoInvest = "CDB";
                            break;
                        case 2:
                            tipoInvest = "Tesouro Selic";
                            break;
                        case 3:
                            tipoInvest = "Ações";
                            break;
                        default:
                            System.out.println("Valor inválido");
                    }

                    System.out.print("Digite o valor a ser investido: R$");
                    valorInvest = input.nextDouble();
                    input.nextLine();
                    Investimento investimento = new Investimento(tipoInvest, valorInvest);

                        System.out.println("Digite o CPF do cliente:");
                        cpf = input.nextLine();

                        if (cpfCheck(cpf)) {
                            System.out.println("⚠ CPF inválido, cadastre o cliente no menu anterior.");
                        }


                    sistemaInvestimentos.adicionarInvestimento(cpf, investimento);
                    break;
                case 3:

                        System.out.println("Digite o CPF do cliente:");
                        cpf = input.nextLine();

                        if (cpfCheck(cpf)) {
                            System.out.println("⚠ CPF inválido, tente novamente.");
                        }


                    List<Investimento> investimentos = sistemaInvestimentos.listarInvestimentos(cpf);

                    if (investimentos == null) {
                        System.out.println("⚠ Cliente não possui investimentos.");
                    } else {
                        System.out.println("📊 Investimentos:");
                        for (Investimento inv : investimentos) {
                            System.out.println("- " + inv);
                        }
                    }
                    break;

                case 4:
                    sistemaInvestimentos.relatorioGeral();
                    break;
            }

        } while (resposta != 0);
    }

    public static boolean cpfCheck(String cpf){
        try {
            Double.parseDouble(cpf);
        } catch (NumberFormatException e) {
            return true;
        }
        return false;
    }
}


