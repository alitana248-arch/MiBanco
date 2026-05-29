package ec.edu.uce.mibanco;

public class Cuenta {

    // ATRIBUTO
    private double saldo;

    // CONSTRUCTOR VACÍO
    public Cuenta(double balance) {

    }

    // GETTER
    public double getSaldo() {
        return saldo;
    }

    // SETTER
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // MÉTODO RETIRO
    public void retiro(int cantidad) {

        if (cantidad <= saldo) {

            saldo = saldo - cantidad;

            System.out.println("Retiro realizado");
            System.out.println("Nuevo saldo: " + saldo);

        } else {

            System.out.println("Saldo insuficiente");
        }
    }

    // MÉTODO DEPÓSITO
    public void deposito(int cantidad) {

        saldo = saldo + cantidad;

        System.out.println("Depósito realizado");
        System.out.println("Nuevo saldo: " + saldo);
    }
}
