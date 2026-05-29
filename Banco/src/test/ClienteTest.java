package test;

import ec.edu.uce.mibanco.Cliente;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClienteTest {

    @Test
    void validarNombreCliente() {
        Cliente cliente = new Cliente();
        cliente.setNombre("Alan");

        assertEquals(
                "Alan",
                cliente.getNombre(),
                "El nombre no coincide"
        );
    }

    @Test
    void validarEdadCliente() {
        Cliente cliente = new Cliente();
        cliente.setEdad(18); // Asignas 18

        assertEquals(
                18,                  // Corregido: Esperamos 18
                cliente.getEdad(),
                "La edad es incorrecta"
        );
    }
}