package Banco;

import java.util.ArrayList;
import Util.InputUtils;
import java.util.Scanner;

public class Main {

    private static ArrayList<ContaBancaria> contas = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n===== BANCO =====");
            System.out.println("1 - Criar Conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Consultar Saldo");
            System.out.println("5 - Listar Clientes");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    criarConta();
                    break;
                case 2:
                    depositar();
                    break;
                case 3:
                    sacar();
                    break;
                case 4:
                    consultarSaldo();
                    break;
                case 5:
                    listarClientes();
                    break;
                case 0:
                    System.out.println("Saindo do Sistema");
                    break;
                default:
                    System.out.println("Digite uma opção válida!");
            }

            }   while(opcao != 0);
        }

        // CRIAR A CONTA
        public static void criarConta() {
            //IDENTIFICAÇÃO
            String titular = InputUtils.lerString("Nome do titular: ");
            double saldoInicial = InputUtils.lerDouble("Saldo inicial: ");
            int tipo = InputUtils.lerInt("Tipo de conta (1 - Corrente | 2 - Poupança): ");

            ContaBancaria conta = null;

            if (tipo == 1) {
                conta = new ContaCorrente(titular, saldoInicial);
            } else if (tipo == 2) {
                conta = new ContaPoupanca(titular, saldoInicial);
            } else {
                System.out.println("Tipo de conta inválido.");
                return;
            }

            contas.add(conta);
            System.out.println("Conta criada com sucesso! Número: " + conta.getNumero());
        }



    //DEPOSITO
    private static void depositar() {
        int numero = InputUtils.lerInt("Número da conta: ");
        ContaBancaria conta = buscarContaPorNumero(numero);

        if (conta == null) {
            System.out.println("Conta não encontrada.");
            return;
        }

        double valor = InputUtils.lerDouble("Valor do depósito: ");
        conta.depositarSaldo(valor);
    }

    //SAQUE

    private static void sacar() {
        int numero = InputUtils.lerInt("Número da conta: ");
        ContaBancaria conta = buscarContaPorNumero(numero);

        if (conta == null) {
            System.out.println("Conta não encontrada.");
            return;
        }

        double valor = InputUtils.lerDouble("Valor do saque: ");
        conta.sacarSaldo(valor);
    }

    //CONSULTAR SALDO
    private static void consultarSaldo() {
        int numero = InputUtils.lerInt("Número da conta: ");
        ContaBancaria conta = buscarContaPorNumero(numero);

        if (conta == null) {
            System.out.println("Conta não encontrada.");
            return;
        }

        conta.consultarSaldo();
    }

    //LISTA DE CLIENTES
    private static void listarClientes() {
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return;
        }

        System.out.println("\n=== CONTAS CADASTRADAS ===");
        for (ContaBancaria c : contas) {
            String tipo = c.getClass().getSimpleName();
            System.out.println("Conta " + c.getNumero() +
                    " | Titular: " + c.getTitular() +
                    " | Tipo: " + tipo +
                    " | Saldo: R$ " + String.format("%.2f", c.getSaldo()));
        }
    }

    private static ContaBancaria buscarContaPorNumero(int numero) {
        for (ContaBancaria conta : contas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        return null;
    }


}