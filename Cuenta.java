public abstract class Cuenta {
    protected String titular;
    protected double saldo;

    public Cuenta(String titular) {
        this.titular = titular;
        this.saldo = 0;
    }

    public abstract boolean depositar(double monto);
    public abstract boolean retirar(double monto);

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }
}