
package pe.edu.cibertec.hotel;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReservaServiceTest {

    private final ReservaService servicio = new ReservaService();

    @Test
    void CP01_registroExitoso() {

        // Arrange
        Reserva reserva = mock(Reserva.class);

        when(reserva.getNumeroHabitacion()).thenReturn("101");
        when(reserva.getNombreCliente()).thenReturn("Camila");
        when(reserva.getFechaReserva()).thenReturn(LocalDate.now().plusDays(1));

        // Act
        String resultado = servicio.registrarReserva(reserva);

        // Assert
        assertEquals("El registro ha sido exitoso", resultado);
    }

    @Test
    void CP02_habitacionInvalida() {

        // Arrange
        Reserva reserva = new Reserva(
                "401",
                "Camila",
                LocalDate.now().plusDays(1)
        );

        // Act
        String resultado = servicio.registrarReserva(reserva);

        // Assert
        assertEquals("Ingrese una habitación valida", resultado);
    }

    @Test
    void CP03_nombreInvalido() {

        // Arrange
        Reserva reserva = new Reserva(
                "101",
                "Ana",
                LocalDate.now().plusDays(1)
        );

        // Act
        String resultado = servicio.registrarReserva(reserva);

        // Assert
        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                resultado
        );
    }

    @Test
    void CP04_fechaInvalida() {

        // Arrange
        Reserva reserva = new Reserva(
                "101",
                "Camila",
                LocalDate.now()
        );

        // Act
        String resultado = servicio.registrarReserva(reserva);

        // Assert
        assertEquals("Debe ingresar una fecha valida", resultado);
    }

    @Test
    void CP05_camposVacios() {

        // Arrange
        Reserva reserva = new Reserva(
                "",
                "Camila",
                LocalDate.now().plusDays(1)
        );

        // Act
        String resultado = servicio.registrarReserva(reserva);

        // Assert
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }
}