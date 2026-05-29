package ec.edu.uce.mibanco;

public class CuentaAhorro extends CuentaD {
    public static final double TASA_INTERES = 0.05;
    private double montoInteres;



    public CuentaAhorro(double balance, double montoInteres) {
        super(balance);
        this.montoInteres = montoInteres;
    }

    public CuentaAhorro(double balance) {
        super(balance);
        this.montoInteres = 0.0;
    }


    public boolean deposito(double monto) {
        if (monto <= 0) {
            return false;
        }

        setBalance(getBalance() + monto);
        return true;
    }




    public boolean retiro(double monto) {
        if (monto > getBalance()) {
            return false;
        }
        setBalance(getBalance() - monto);
        return true;
    }

    public double calculoInteres() {
        double interesCalculado = getBalance() * TASA_INTERES;
        this.montoInteres += interesCalculado;
        return interesCalculado;
    }


    public String toString() {
        return "Cuenta de Ahorro: [" + super.toString()+  "] [interes: " + String.format("%.2f", montoInteres) + "]";
    }
}