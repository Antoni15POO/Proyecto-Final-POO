/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class SistemaHotel {

    protected Empleado[] empleados;
    protected Habitacion[] habitaciones;
    protected Huesped[] huespedes;
    protected Reservacion[] reservas;
    protected ServicioAdicional[] servicios;

    protected int contEmpleados = 0;
    protected int contHabitaciones = 0;
    protected int contHuespedes = 0;
    protected int contReservas = 0;
    protected int contServicios = 0;

    public SistemaHotel(int maxEmpleados, int maxHab, int maxHuespedes, int maxReservas, int maxServicios) {
        empleados = new Empleado[maxEmpleados];
        habitaciones = new Habitacion[maxHab];
        huespedes = new Huesped[maxHuespedes];
        reservas = new Reservacion[maxReservas];
        servicios = new ServicioAdicional[maxServicios];
    }

    public boolean login(String user, String pass) {
        for (int i = 0; i < contEmpleados; i++) {
            if (empleados[i].autenticar(user, pass)) {
                return true;
            }
        }
        return false;
    }
}
