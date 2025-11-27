package modelo;
public class TestmetodosAyR {
    public static void main(String[] args) {
        // 1. Sistema inicial
        SistemaHotel sistema = new SistemaHotel(
                10,  // empleados
                10,  // habitaciones
                10,  // huespedes
                10,  // reservas
                10   // servicios
        );
        // 2. Crear empleado administrador y recepcionista
        Administrador admin = new Administrador("12345678", "Luis", "Gomez", "admin", "1234");
        Recepcionista recepcionista = new Recepcionista("87654321", "Maria", "Fernandez", "maria", "1111");
        sistema.empleados[sistema.contEmpleados++] = admin;
        sistema.empleados[sistema.contEmpleados++] = recepcionista;
        // 3. Crear habitaciones
        Habitacion h1 = new Habitacion(101, 2, 150.0, "Doble");
        Habitacion h2 = new Habitacion(102, 1, 100.0, "Simple");
        sistema.habitaciones[sistema.contHabitaciones++] = h1;
        sistema.habitaciones[sistema.contHabitaciones++] = h2;
        // 4. Crear huéspedes
        Huesped h = new Huesped("11112222", "Carlos", "Ramos", "987654321");
        sistema.huespedes[sistema.contHuespedes++] = h;
        // 5. Crear servicios adicionales
        ServicioAdicional lavanderia = new ServicioAdicional("Lavanderia", 20.0);
        ServicioAdicional frigobar = new ServicioAdicional("Frigobar", 15.0);
        sistema.servicios[sistema.contServicios++] = lavanderia;
        sistema.servicios[sistema.contServicios++] = frigobar;
        // PRUEBAS DEL ADMINISTRADOR
        System.out.println("\n=====================");
        System.out.println("PRUEBAS DEL ADMINISTRADOR");
        System.out.println("=====================");
        System.out.println("\n-- 1. gestionarEmpleados() --");
        admin.gestionarEmpleados(sistema);
        System.out.println("\n-- 2. gestionarHabitaciones() --");
        admin.gestionarHabitaciones(sistema);
        System.out.println("\n-- 3. gestionarServicios() --");
        admin.gestionarServicios(sistema);
        System.out.println("\n-- 4. gestionarReportes() --");
        admin.gestionarReportes(sistema);
        // PRUEBAS DEL RECEPCIONISTA
        System.out.println("\n=====================");
        System.out.println("PRUEBAS DEL RECEPCIONISTA");
        System.out.println("=====================");
        System.out.println("\n-- 1. gestionarHuespedes() --");
        recepcionista.gestionarHuespedes(sistema);
        System.out.println("\n-- 2. crearReservacion() --");
        recepcionista.crearReservacion(sistema, h, "2025-11-20", "2025-11-21", "Doble");
        // obtener la reserva recién creada
        Reservacion r = sistema.reservas[0];
        System.out.println("\n-- 3. modificarReservacion() --");
        recepcionista.modificarReservacion(r, "2025-11-22", "2025-11-23", "Suite");
        System.out.println("\n-- 4. realizarCheckIn() --");
        recepcionista.realizarCheckIn(r, h1);
        // Crear estadía
        Estadia estadia = new Estadia(r, 10);
        System.out.println("\n-- 5. registrarConsumo() --");
        recepcionista.registrarConsumo(estadia, lavanderia, 2);
        recepcionista.registrarConsumo(estadia, frigobar, 1);
        System.out.println("\n-- 6. realizarCheckOut() --");
        recepcionista.realizarCheckOut(r);
        // 7. eliminarReservacion()
        System.out.println("\n-- 7. eliminarReservacion() --");
        recepcionista.eliminarReservacion(sistema, 0);
        System.out.println("\nPruebas finalizadas.");
    }
}
