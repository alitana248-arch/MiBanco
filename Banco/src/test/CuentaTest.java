package test;

//import ec.edu.uce.mibanco.Cuenta;
import ec.edu.uce.mibanco.Cuenta;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CuentaTest {
    double balance=0;
    @Test
    void deposito() {


        Cuenta cuenta = new Cuenta(balance);

        cuenta.setSaldo(100);

        cuenta.deposito(50);

        assertEquals(
                150,
                cuenta.getSaldo(),
                "El depósito no fue correcto"
        );
    }

    @Test
    void retiro() {

        Cuenta cuenta = new Cuenta(balance);

        cuenta.setSaldo(200);

        cuenta.retiro(50);

        assertEquals(
                150,
                cuenta.getSaldo(),
                "El retiro no fue correcto"
        );
    }

    @Test
    void saldoInsuficiente() {

        Cuenta cuenta = new Cuenta(balance);

        cuenta.setSaldo(100);

        cuenta.retiro(200);

        assertEquals(
                100,
                cuenta.getSaldo(),
                "El saldo cambió incorrectamente"
        );
    }
}