package Banco;

public interface Banco {
    void consultarSaldo();
    void depositarSaldo(double valor);
    void sacarSaldo(double valor);
}
