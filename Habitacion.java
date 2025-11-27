/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Habitacion {
    protected int numero;
    protected int capacidad;
    protected double precioNoche;
    protected String tipo;
    protected String estado; // "Limpia", "Sucia", "Libre", "Ocupada"

    public Habitacion(int numero, int capacidad, double precioNoche, String tipo) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.precioNoche = precioNoche;
        this.tipo = tipo;
        this.estado = "Limpia";
    }
    
     public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public double getPrecioNoche() {
        return precioNoche;
    }

    public void setPrecioNoche(double precioNoche) {
        this.precioNoche = precioNoche;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void marcarLimpia() { estado = "Limpia"; }
    public void marcarSucio() { estado = "Sucia"; }
    public void marcarOcupada() { estado = "Ocupada"; }
    public void marcarLibre() { estado = "Libre"; }
}
