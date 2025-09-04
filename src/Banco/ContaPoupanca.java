package Banco;

public class ContaPoupanca extends ContaBancaria implements Banco{

    public ContaPoupanca(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public void depositarSaldo(double valor) {
        valor = valor - (valor * 0.01);
        saldo += valor;
        System.out.println("Depósito de R$ " + String.format("%.2f", valor) +
                " (1% de taxa) realizado na Conta Poupança " + getNumero() + ".");

    }

}
