public class CuentaCorriente extends Cuenta {
    private double limiteSobregiro = 500;

    public CuentaCorriente(String titular) {
        super(titular);
    }

    @Override
    public boolean depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            return true;
        }
        return false;
    }

    @Override
    public boolean retirar(double monto) {
        if (monto > 0 && saldo - monto >= -limiteSobregiro) {
            saldo -= monto;
            return true;
        }
        return false;
    }
}