
package pe.edu.cibertec.hotel;

public class ReservaService {

    public String registrarReserva(Reserva reserva) {

        if (!reserva.getNumeroHabitacion().matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        return "El registro ha sido exitoso";
    }
}