/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Estadia {
    protected Reservacion reserva;
    protected Consumo[] consumos;
    private int contadorConsumos;

    public Estadia(Reservacion reserva, int maxConsumos) {
        this.reserva = reserva;
        this.consumos = new Consumo[maxConsumos];
        this.contadorConsumos = 0;
    }

    public void registrarConsumo(Consumo consumo) {
        if (contadorConsumos < consumos.length) {
            consumos[contadorConsumos] = consumo;
            contadorConsumos++;
        }
    }

    // Si quieres usar número fijo de noches:
    public int calcularNoches() {
        return 1; // o puedes pedirlo por parámetro
    }

    public double calcularTotal() {
        double total = reserva.habitacionAsignada.precioNoche * calcularNoches();
        for (int i = 0; i < contadorConsumos; i++) {
            total += consumos[i].calcularSubtotal();
        }
        return total;
    }
}
