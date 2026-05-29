package ec.edu.uce.mibanco;

public class Director extends Empleado {

    private double presupuesto;
    public Director(){
        super();
        this.presupuesto=1000.0;
    }
    public Director(int idEmp, String nombre, String ssn, double salario, String departamento, double presupuesto){
        super(idEmp, nombre, ssn, salario);
        this.presupuesto= presupuesto;
    }
    // to string

    @Override
    public String toString() {
        return "Director{" +
                "presupuesto=" + presupuesto +
                '}';
    }
}
