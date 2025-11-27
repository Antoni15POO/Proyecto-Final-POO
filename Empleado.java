/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public abstract class Empleado extends Persona {
    protected String login;
    protected String clave;
    protected String rol;

    public Empleado(String dni, String nombre, String apellido, String login, String clave, String rol) {
        super(dni, nombre, apellido);
        this.login = login;
        this.clave = clave;
        this.rol = rol;
    }
    //Aplicar getter and setteer
    public String getlogin(){
        return login;
    }
    public void setlogin(String nuevologin){
        nuevologin = login;
    }
    public String getclave(){
        return clave;
    }
    public void setclave(String nuevoclave){
        nuevoclave = clave;
    }
    public String getrol(){
        return rol;
    }
    public void setrol(String nuevorol){
        nuevorol = rol;
    }
   
    public boolean autenticar(String user, String pass) {
        return login.equals(user) && clave.equals(pass);
    }

    public abstract String getRol();
}
