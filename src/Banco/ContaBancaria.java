package Banco;

public abstract class ContaBancaria implements Banco {
    private static int PROXIMA_CONTA = 1;

    protected final int numero;
    protected String titular;
    protected double saldo;

    public ContaBancaria(String titular,double saldoInicial) {
        this.numero = PROXIMA_CONTA++;
        this.titular = titular;
        this.saldo = saldoInicial;
    }
    @Override
    public void consultarSaldo() {
        System.out.println("Conta " + numero + " | Titular: " + titular + " | Saldo: R$ " + String.format("%.2f", saldo));
    }
    @Override
    public void depositarSaldo(double valor) {
        System.out.println("Deposito no valor de " + valor);

    }

    @Override
    public void sacarSaldo(double valor) {
        if (valor > saldo) {
            System.out.println("Saldo insuficiente!");
        } else {
            saldo -= valor;
            System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado com sucesso.");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

}
