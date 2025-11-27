
package modelo;

public class Huesped extends Persona {
    private String telefono;

    public Huesped(String dni, String nombre, String apellido, String telefono) {
        super(dni, nombre, apellido);
        this.telefono = telefono;
    }
    
    public String gettelefono(){
        return telefono;
    }
    public void settelefono(String nuevotelefono){
        nuevotelefono = telefono;
    }

    public void registrarReservacion() {}
    public void modificarDatos() {}
}

