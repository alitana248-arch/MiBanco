package main;

import ec.edu.uce.mibanco.Director;
import ec.edu.uce.mibanco.Empleado;
import ec.edu.uce.mibanco.Gerente;

public class MainDirector {
    public static void main(String[] args) {

        Empleado emp = new Empleado();
        emp.setIdEmp(101); // Se asigna el ID directamente sin 'if'
        System.out.println("ID: " + emp.getIdEmp());

        Empleado empleado1 = new Empleado(101, "Maria", "246", 450.0);
        System.out.println("Emp1: " + empleado1.getIdEmp() + ", Nombre: " + empleado1.getNombre() + ", SSN: " + empleado1.getSnn() + ", Salario: " + empleado1.getSalario());


        Gerente empleado2 = new Gerente(2, "Juan", "123", 600.0, "Ventas");
        System.out.println("Emp2:"+ empleado2.getIdEmp()+", Nombre: " + empleado2.getNombre() + ", SSN:" + empleado2.getSnn() + ", Salario: " + empleado2.getSalario());
        Director empleado3 = new Director(3, "Ana", "1254", 500.0, "Ventas", 500.0);
        System.out.println("Emp3:" + empleado3.getIdEmp() + ", Nombre: " + empleado3.getNombre()+ ", SNN:" + empleado3.getSnn()+ ", Salario: "+ empleado3.getSalario());

        //System.out.println(empleado2);
        //System.out.println(empleado3);

        Gerente ger = new Gerente(5, "Alex", "123", 450.0, "Marketing");

        // ger.agregarEmpleado(emp);
        System.out.println(ger.agregarEmpleado(empleado2));
        System.out.println(ger.agregarEmpleado(empleado3));
        System.out.println(ger.agregarEmpleado(empleado3));
        System.out.println(ger.reporteEquipo());
        System.out.println(ger.elimarEmpleado(empleado2));

        System.out.println(ger.reporteEquipo());
    }
}
