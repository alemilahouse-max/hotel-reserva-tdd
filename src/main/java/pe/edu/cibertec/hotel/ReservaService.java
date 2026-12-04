
package pe.edu.cibertec.hotel;

import java.time.LocalDate;

public class ReservaService {

    private static final String PATRON_HABITACION = "[123][0-9]{2}";
    private static final String PATRON_NOMBRE = "\\p{L}{4,}";

    public String registrarReserva(Reserva reserva) {

        // Validar campos obligatorios
        if (tieneCamposVacios(reserva)) {
            return "Debe ingresar los datos requeridos";
        }

        // Validar número de habitación
        if (!reserva.getNumeroHabitacion().matches(PATRON_HABITACION)) {
            return "Ingrese una habitación valida";
        }

        // Validar nombre del cliente
        if (!reserva.getNombreCliente().matches(PATRON_NOMBRE)) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        // Validar fecha de reserva
        if (!reserva.getFechaReserva().isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }

        return "El registro ha sido exitoso";
    }

    private boolean tieneCamposVacios(Reserva reserva) {
        return reserva == null ||
                reserva.getNumeroHabitacion() == null ||
                reserva.getNumeroHabitacion().isBlank() ||
                reserva.getNombreCliente() == null ||
                reserva.getNombreCliente().isBlank() ||
                reserva.getFechaReserva() == null;
    }
}