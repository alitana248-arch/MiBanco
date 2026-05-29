package ec.edu.uce.mibanco;

public abstract class CuentaD {
    private double balance;

    /**constructor por defecto
     *
     */
    public CuentaD(){
        this.balance=100.0;

    }
    //constructor con parametro
    public CuentaD(double inicioBalance){
        this.balance = inicioBalance;
    }

    //get y set

    public double getBalance() {
        return this.balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    //metodos abstractos
    public abstract boolean deposito(double monto);
    public abstract boolean retiro(double monto);

    //Strin to String
    public String toString(){
        return "Saldo: " + String.format("%.2f",balance);

    }

}

