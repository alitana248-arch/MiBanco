package ec.edu.uce.mibanco;

public class CuentaCorriente extends CuentaD {
    private double sobregiro;


    // Constructor 1: Completo
    public CuentaCorriente(double balance, double sobregiro) {
        super(balance);
        this.sobregiro = sobregiro;
    }

    // Constructor 2: Sobrecarga (Solo balance)
    public CuentaCorriente(double balance) {
        super(balance);
        this.sobregiro = 0.0;
    }


    public boolean deposito(double monto) {

        if (monto <= 0) {
            return false;
        }
        setBalance(getBalance() + monto);
        return true;
    }




    public boolean retiro(double monto) {
        // Regla: Puede retirar fondos iguales al saldo + el sobregiro disponible
        double disponibleTotal = getBalance() + this.sobregiro;

        if (monto > disponibleTotal) {
            return false; // Fondos insuficientes incluso con sobregiro
        }

        if (monto <= getBalance()) {
            // Caso 1: El saldo alcanza perfectamente
            setBalance(getBalance() - monto);
        } else {
            // Caso 2: El saldo no alcanza, se usa el sobregiro
            double faltante = monto - getBalance();
            setBalance(0); // El saldo se agota por completo
            this.sobregiro -= faltante; // Se reduce el sobregiro disponible
        }
        return true;
    }

    // Formato exacto solicitado en el enunciado
    @Override
    public String toString() {
        return "Cuenta Corriente: [saldo actual : " + String.format("%.2f", getBalance()) + "] [sobregiro: " + String.format("%.2f", sobregiro) + "]";
    }
}
