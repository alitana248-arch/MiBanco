package main;

import ec.edu.uce.mibanco.Banco;
import ec.edu.uce.mibanco.Cliente;
import ec.edu.uce.mibanco.Cuenta;

import java.util.Scanner;
import java.util.regex.Pattern;

public class main {

    static Scanner sc = new Scanner(System.in);

    // =========================
    // VALIDACIONES
    // =========================

    public static boolean validarTexto(String texto) {

        return Pattern.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+", texto);
    }

    public static boolean validarNumeros(String numero) {

        return Pattern.matches("[0-9]+", numero);
    }

    static double balance=0;

    public static void main(String[] args) {

        Banco banco = new Banco();
        Cliente cliente = new Cliente();
        Cuenta cuenta = new Cuenta(balance);

        int opcion;

        do {

            System.out.println("\n=================================");
            System.out.println("       BIENVENIDO AL BANCO");
            System.out.println("=================================");
            System.out.println("1. Registrar Banco");
            System.out.println("2. Registrar Cliente");
            System.out.println("3. Crear Cuenta");
            System.out.println("4. Depositar");
            System.out.println("5. Retirar");
            System.out.println("6. Mostrar Datos");
            System.out.println("0. Salir");

            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                // =====================================
                // REGISTRAR BANCO
                // =====================================

                case 1:

                    String nombreBanco;

                    do {

                        System.out.print("Ingrese nombre del banco: ");
                        nombreBanco = sc.nextLine();

                        if (!validarTexto(nombreBanco)) {

                            System.out.println("ERROR: Solo letras");

                        }

                    } while (!validarTexto(nombreBanco));

                    banco.setNombre(nombreBanco);

                    System.out.println("Banco registrado correctamente");

                    break;

                // =====================================
                // REGISTRAR CLIENTE
                // =====================================

                case 2:

                    String idTexto;

                    do {

                        System.out.print("Ingrese ID: ");
                        idTexto = sc.nextLine();

                        if (!validarNumeros(idTexto)) {

                            System.out.println("ERROR: Solo números");

                        }

                    } while (!validarNumeros(idTexto));

                    cliente.setId(Integer.parseInt(idTexto));

                    String nombreCliente;

                    do {

                        System.out.print("Ingrese nombre: ");
                        nombreCliente = sc.nextLine();

                        if (!validarTexto(nombreCliente)) {

                            System.out.println("ERROR: Solo letras");

                        }

                    } while (!validarTexto(nombreCliente));

                    cliente.setNombre(nombreCliente);

                    String edadTexto;

                    do {

                        System.out.print("Ingrese edad: ");
                        edadTexto = sc.nextLine();

                        if (!validarNumeros(edadTexto)) {

                            System.out.println("ERROR: Solo números");

                        }

                    } while (!validarNumeros(edadTexto));

                    cliente.setEdad(Integer.parseInt(edadTexto));

                    System.out.println("Cliente registrado correctamente");

                    break;

                // =====================================
                // CREAR CUENTA
                // =====================================

                case 3:

                    String saldoTexto;

                    do {

                        System.out.print("Ingrese saldo inicial: ");
                        saldoTexto = sc.nextLine();

                        if (!validarNumeros(saldoTexto)) {

                            System.out.println("ERROR: Solo números");

                        }

                    } while (!validarNumeros(saldoTexto));

                    cuenta.setSaldo(Double.parseDouble(saldoTexto));

                    System.out.println("Cuenta creada correctamente");

                    break;

                // =====================================
                // DEPÓSITO
                // =====================================

                case 4:

                    String depositoTexto;

                    do {

                        System.out.print("Ingrese cantidad a depositar: ");
                        depositoTexto = sc.nextLine();

                        if (!validarNumeros(depositoTexto)) {

                            System.out.println("ERROR: Solo números");

                        }

                    } while (!validarNumeros(depositoTexto));

                    cuenta.deposito(Integer.parseInt(depositoTexto));

                    break;


                case 5:

                    String retiroTexto;

                    do {

                        System.out.print("Ingrese cantidad a retirar: ");
                        retiroTexto = sc.nextLine();

                        if (!validarNumeros(retiroTexto)) {

                            System.out.println("ERROR: Solo números");

                        }

                    } while (!validarNumeros(retiroTexto));

                    cuenta.retiro(Integer.parseInt(retiroTexto));

                    break;

                // =====================================
                // MOSTRAR DATOS
                // =====================================

                case 6:

                    System.out.println("\n====== DATOS DEL BANCO ======");

                    System.out.println("Banco: " + banco.getNombre());

                    System.out.println("\n====== DATOS DEL CLIENTE ======");

                    System.out.println("ID: " + cliente.getId());
                    System.out.println("Nombre: " + cliente.getNombre());
                    System.out.println("Edad: " + cliente.getEdad());

                    System.out.println("\n====== DATOS DE LA CUENTA ======");

                    System.out.println("Saldo: $" + cuenta.getSaldo());

                    break;

                // =====================================
                // SALIR
                // =====================================

                case 0:

                    System.out.println("Gracias por usar el sistema bancario");
                    break;

                default:

                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }
}