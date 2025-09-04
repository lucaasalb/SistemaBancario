package Banco;

public class ContaCorrente extends ContaBancaria implements Banco {


    public ContaCorrente(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public void depositarSaldo(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para depósito.");
            return;
        }
        saldo += valor;
        System.out.println("Depósito de R$ " + String.format("%.2f", valor) + " realizado na Conta Corrente " + getNumero() + ".");
    }

}
