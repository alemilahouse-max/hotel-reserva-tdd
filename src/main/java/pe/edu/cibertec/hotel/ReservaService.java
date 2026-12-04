
package pe.edu.cibertec.hotel;

public class ReservaService {

    private static final String PATRON_HABITACION = "[123][0-9]{2}";
    private static final String PATRON_NOMBRE = "\\p{L}{4,}";

    public String registrarReserva(Reserva reserva) {

        // Validar número de habitación
        if (!reserva.getNumeroHabitacion().matches(PATRON_HABITACION)) {
            return "Ingrese una habitación valida";
        }

        // Validar nombre del cliente
        if (!reserva.getNombreCliente().matches(PATRON_NOMBRE)) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        return "El registro ha sido exitoso";
    }
}