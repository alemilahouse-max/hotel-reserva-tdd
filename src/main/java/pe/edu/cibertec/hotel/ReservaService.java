
package pe.edu.cibertec.hotel;

public class ReservaService {

    private static final String PATRON_HABITACION = "[123][0-9]{2}";

    public String registrarReserva(Reserva reserva) {

        if (!reserva.getNumeroHabitacion().matches(PATRON_HABITACION)) {
            return "Ingrese una habitación valida";
        }

        return "El registro ha sido exitoso";
    }
}
