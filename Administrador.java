
package modelo;

public class Administrador extends Empleado {

    public Administrador(String dni, String nombre, String apellido, String login, String clave) {
        super(dni, nombre, apellido, login, clave, "Administrador");
    }

    @Override
    public String getRol() {
        return "Administrador";
    }

    public void gestionarEmpleados(SistemaHotel sistema) {
    System.out.println("\n=== LISTA DE EMPLEADOS ===");

    if (sistema.contEmpleados == 0) {
        System.out.println("No hay empleados registrados.");
        return;
    }
    for (int i = 0; i < sistema.contEmpleados; i++) {
        Empleado e = sistema.empleados[i];
        System.out.println((i + 1) + ". " + e.obtenerDatos() + " - Rol: " + e.getRol());
    }
    }
    public void gestionarHabitaciones(SistemaHotel sistema) {
    System.out.println("\n=== GESTION DE HABITACIONES ===");

    if (sistema.contHabitaciones == 0) {
        System.out.println("No hay habitaciones registradas.");
        return;
    }
    for (int i = 0; i < sistema.contHabitaciones; i++) {
        Habitacion h = sistema.habitaciones[i];
        System.out.println("Habitacion " + h.getNumero()
                + " | Tipo: " + h.getTipo()
                + " | Precio: S/ " + h.getPrecioNoche()
                + " | Estado: " + h.getEstado());
    }
    }
    public void gestionarServicios(SistemaHotel sistema) {
    System.out.println("\n=== SERVICIOS ADICIONALES ===");
    if (sistema.contServicios == 0) {
        System.out.println("No hay servicios registrados.");
        return;
    }
    for (int i = 0; i < sistema.contServicios; i++) {
        ServicioAdicional s = sistema.servicios[i];
        System.out.println("- " + s.getNombre() + ": S/ " + s.getPrecio());
    }
    }
    public void gestionarReportes(SistemaHotel sistema) {
        System.out.println("\n=== REPORTE DE OCUPACION ===");

    int libres = 0;
    int ocupadas = 0;
    int sucias = 0;

    for (int i = 0; i < sistema.contHabitaciones; i++) {
        Habitacion h = sistema.habitaciones[i];
        String estado = h.getEstado();
        if (estado.equals("Libre")) {
            libres++;
        } else if (estado.equals("Ocupada")) {
            ocupadas++;
        } else if (estado.equals("Sucia")) {
            sucias++;
        }
    }
    System.out.println("Habitaciones libres: " + libres);
    System.out.println("Habitaciones ocupadas: " + ocupadas);
    System.out.println("Habitaciones sucias: " + sucias);
    }
}

