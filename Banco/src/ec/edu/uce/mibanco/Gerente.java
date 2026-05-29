package ec.edu.uce.mibanco;

public class Gerente extends Empleado {

    public boolean agregarEmpleado(Empleado e) {
        return true;
    }

    public String reporteEquipo() {
        return "Lista de empleados...";
    }

    public boolean elimarEmpleado(Empleado e) {
        return true;
    }
    //atributos
    private int idEmp;
    private String nombre;
    private String snn;
    private double salario;
    private String departamento;

    //constructor vacio
    public Gerente (){

    }
    // constructor con parametros

    public Gerente(int idEmp, String nombre, String snn, double salario, String departamento) {
        this.idEmp = idEmp;
        this.nombre = nombre;
        this.snn = snn;
        this.salario = salario;
        this.departamento=departamento;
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

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    // to string


    public String toString() {
        return "Empleado{" +
                "idEmp=" + idEmp +
                ", nombre='" + nombre + '\'' +
                ", snn='" + snn + '\'' +
                ", salario=" + salario +
                ", departamento='" + departamento + '\'' +
                '}';
    }

}
