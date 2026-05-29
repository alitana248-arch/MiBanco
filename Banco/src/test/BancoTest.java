package test;

//import ec.edu.uce.mibanco.Banco;
import ec.edu.uce.mibanco.Banco;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BancoTest {

    @Test
    void validarNombreBanco() {

        Banco banco = new Banco();

        banco.setNombre("Banco Pichincha");

        assertEquals(
                "Banco Pichincha",
                banco.getNombre(),
                "El nombre del banco es incorrecto"
        );
    }
}