/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodomus;

public class Usuario {
    private String nombre;

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    public void operarDispositivo(DispositivoBasico dispositivo) {
        System.out.println("USUARIO " + this.nombre + " está operando: " + dispositivo.getNombre());
        dispositivo.encender();
    }
}