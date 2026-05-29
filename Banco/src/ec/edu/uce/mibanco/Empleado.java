package ec.edu.uce.mibanco;

public class Empleado {
    //atributos
    private int idEmp;
    private String nombre;
    private String snn;
    private double salario;

    //constructor vacio
    public Empleado (){

    }
    // constructor con parametros

    public Empleado(int idEmp, String nombre, String snn, double salario) {
        this.idEmp = idEmp;
        this.nombre = nombre;
        this.snn = snn;
        this.salario = salario;
    }


    // get and set

    public int getIdEmp() {
        return idEmp;
    }

    public void setIdEmp(int idEmp) {
        this.idEmp = idEmp;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSnn() {
        return snn;
    }

    public void setSnn(String snn) {
        this.snn = snn;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }


    // to string


    public String toString() {
        return "Empleado{" +
                "idEmp=" + idEmp +
                ", nombre='" + nombre + '\'' +
                ", snn='" + snn + '\'' +
                ", salario=" + salario ;
    }
}
