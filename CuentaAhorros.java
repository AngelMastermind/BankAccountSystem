public class CuentaAhorros extends Cuenta {

    public CuentaAhorros(String titular) {
        super(titular);
    }

    @Override
    public boolean depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            saldo += (monto * 0.05); 
            return true;
        }
        return false;
    }

    @Override
    public boolean retirar(double monto) {
        if (monto > 0 && saldo >= monto) {
            saldo -= monto;
            return true;
        }
        return false;
    }
}