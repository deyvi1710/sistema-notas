import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServicioNotasTest {

    private ServicioNotas servicio;

    @BeforeEach
    void setUp() {
        servicio = new ServicioNotas();
    }

    @Test
    void calcularPromedioCorrectamente() {
        // 15*0.20 + 14*0.20 + 16*0.25 + 18*0.35 = 3.0 + 2.8 + 4.0 + 6.3 = 16.1
        double resultado = servicio.calcularPromedio(15, 14, 16, 18);
        assertEquals(16.1, resultado, 0.001);
    }

    @Test
    void validarEstudianteAprobado() {
        double promedio = servicio.calcularPromedio(15, 14, 16, 18); // 16.1
        assertEquals("Aprobado", servicio.obtenerEstado(promedio));
    }

    @Test
    void validarEstudianteDesaprobado() {
        double promedio = servicio.calcularPromedio(8, 7, 6, 5); // 8*0.20+7*0.20+6*0.25+5*0.35 = 1.6+1.4+1.5+1.75 = 6.25
        assertEquals("Desaprobado", servicio.obtenerEstado(promedio));
    }

    @Test
    void validarRequiereRecuperacion() {
        // promedio entre 10 y 12.99
        double promedio = servicio.calcularPromedio(10, 11, 12, 11); // 10*0.20+11*0.20+12*0.25+11*0.35 = 2.0+2.2+3.0+3.85 = 11.05
        assertTrue(servicio.requiereRecuperacion(promedio));
    }

    @Test
    void validarNoRequiereRecuperacion() {
        // promedio menor a 10
        double promedio = servicio.calcularPromedio(5, 5, 5, 5); // 5*1.0 = 5.0
        assertFalse(servicio.requiereRecuperacion(promedio));
    }
}
