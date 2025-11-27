/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class TestHotel {

    public static void main(String[] args) {

        // 1. CREACIÓN DEL SISTEMA
        SistemaHotel sistema = new SistemaHotel(
                10,  // empleados
                10,  // habitaciones
                10,  // huespedes
                10,  // reservas
                10   // servicios
        );
        // 2. CREAR EMPLEADOS
        Administrador admin = new Administrador("12345678", "Luis", "Gomez", "admin", "1234");
        Recepcionista recep = new Recepcionista("87654321", "Maria", "Fernandez", "maria", "1111");
        sistema.empleados[sistema.contEmpleados++] = admin;
        sistema.empleados[sistema.contEmpleados++] = recep;
        System.out.println("Empleados cargados correctamente.");
        // 3. CREAR HABITACIONES
        Habitacion h1 = new Habitacion(101, 2, 150.0, "Doble");
        Habitacion h2 = new Habitacion(102, 1, 100.0, "Simple");
        sistema.habitaciones[sistema.contHabitaciones++] = h1;
        sistema.habitaciones[sistema.contHabitaciones++] = h2;
        System.out.println("Habitaciones registradas.");
        // 4. CREAR HUÉSPED
        Huesped huesped = new Huesped("11112222", "Carlos", "Ramos", "987654321");
        sistema.huespedes[sistema.contHuespedes++] = huesped;
        System.out.println("Huesped registrado.");
        // 5. CREAR SERVICIOS ADICIONALES
        ServicioAdicional lavanderia = new ServicioAdicional("Lavanderia", 20.0);
        ServicioAdicional frigobar = new ServicioAdicional("Frigobar", 15.0);
        sistema.servicios[sistema.contServicios++] = lavanderia;
        sistema.servicios[sistema.contServicios++] = frigobar;
        System.out.println("Servicios adicionales registrados.");
        // 6. CREAR RESERVACIÓN
        Reservacion reserva = new Reservacion(huesped, "2025-11-20", "2025-11-21", "Doble");
        sistema.reservas[sistema.contReservas++] = reserva;
        System.out.println("Reserva creada.");
        // 7. ASIGNAR HABITACIÓN (CHECK-IN)
        reserva.asignarHabitacion(h1);
        h1.marcarOcupada();
        System.out.println("Check-in realizado. Habitacion asignada: " + h1);
        // 8. CREAR ESTADÍA
        Estadia estadia = new Estadia(reserva, 10);
        // 9. REGISTRAR CONSUMOS
        Consumo c1 = new Consumo(lavanderia, 2);  // 2 servicios lavandería
        Consumo c2 = new Consumo(frigobar, 1);    // 1 consumo frigobar
        estadia.registrarConsumo(c1);
        estadia.registrarConsumo(c2);
        System.out.println("Consumos registrados.");
        // 10. CALCULAR TOTAL
        double total = estadia.calcularTotal();
        System.out.println("------------------------------");
        System.out.println("FACTURA FINAL");
        System.out.println("Huesped: " + huesped.obtenerDatos());
        System.out.println("Habitacion: " + reserva.habitacionAsignada);
        System.out.println("Noches: " + estadia.calcularNoches());
        System.out.println("Total a pagar: S/ " + total);
        System.out.println("------------------------------");
        // 11. CHECK-OUT
        h1.marcarSucio();
        System.out.println("Check-out realizado. Habitacion marcada como sucia.");
    }
}
