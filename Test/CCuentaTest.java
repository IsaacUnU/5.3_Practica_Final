import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CCuentaTest {

    @Test
    void testIngresar() {
        CCuenta cuenta = new CCuenta();

        // Caso normal: ingresar 100
        assertEquals(0, cuenta.ingresar(100));
        assertEquals(100, cuenta.dSaldo);

        // Caso error: ingresar negativo
        assertEquals(1, cuenta.ingresar(-50));
    }

    @Test
    void testRetirar() {
        CCuenta cuenta = new CCuenta();
        cuenta.ingresar(500); // Saldo inicial para la prueba

        // Caso normal: retirar 100
        cuenta.retirar(100);
        assertEquals(400, cuenta.dSaldo);

        // Caso error: retirar más de lo que hay (el saldo no debe cambiar)
        cuenta.retirar(1000);
        assertEquals(400, cuenta.dSaldo);

        // Caso error: retirar cantidad negativa
        cuenta.retirar(-20);
        assertEquals(400, cuenta.dSaldo);
    }
}