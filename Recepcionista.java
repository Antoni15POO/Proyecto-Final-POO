
package modelo;

public class Recepcionista extends Empleado {

    public Recepcionista(String dni, String nombre, String apellido, String login, String clave) {
        super(dni, nombre, apellido, login, clave, "Recepcionista");
    }

    @Override
    public String getRol() {
        return "Recepcionista";
    }

    public void gestionarHuespedes(SistemaHotel sistema) {
        System.out.println("\n=== LISTA DE HUESPEDES ===");
    if (sistema.contHuespedes == 0) {
        System.out.println("No hay huespedes registrados.");
        return;
    }
    for (int i = 0; i < sistema.contHuespedes; i++) {
        System.out.println((i + 1) + ". " + sistema.huespedes[i].obtenerDatos());
    }
    }
    public void crearReservacion(SistemaHotel sistema, Huesped h, String inicio, String fin, String tipo) {
            Reservacion r = new Reservacion(h, inicio, fin, tipo);
    sistema.reservas[sistema.contReservas++] = r;
    System.out.println("Reservacion creada para " + h.obtenerDatos());
    }
    public void modificarReservacion(Reservacion r, String nuevaInicio, String nuevaFin, String nuevoTipo) {
    r.setFechaInicio(nuevaInicio);
    r.setFechaFin(nuevaFin);
    r.setTipoHabitacion(nuevoTipo);
    System.out.println("Reservacion actualizada correctamente.");
    }
    public void eliminarReservacion(SistemaHotel sistema, int index) {
    if (index < 0 || index >= sistema.contReservas) {
        System.out.println("Indice invalido.");
        return;
    }
    for (int i = index; i < sistema.contReservas - 1; i++) {
        sistema.reservas[i] = sistema.reservas[i + 1];
    }
    sistema.contReservas--;
    System.out.println("Reservacion eliminada correctamente.");
    }
    public void realizarCheckIn(Reservacion r, Habitacion h) {
    r.asignarHabitacion(h);
    h.marcarOcupada();
    System.out.println("Check-in realizado para el huesped: "
                       + r.getHuesped().obtenerDatos());
    }
    public void realizarCheckOut(Reservacion r) {
    r.getHabitacionAsignada().marcarSucio();
    System.out.println("Check-out completado. Habitacion marcada como sucia.");
    }
    public void registrarConsumo(Estadia e, ServicioAdicional s, int cantidad) {
    Consumo c = new Consumo(s, cantidad);
    e.registrarConsumo(c);
    System.out.println("Consumo registrado: " + s.getNombre() + " x " + cantidad);
    }
}
