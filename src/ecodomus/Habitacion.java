/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodomus;
import java.util.ArrayList;

public class Habitacion {
    private String nombre;
    private ArrayList<DispositivoBasico> dispositivos;

    public Habitacion(String nombre) {
        this.nombre = nombre;
        this.dispositivos = new ArrayList<>();
    }

    public void instalarDispositivo(DispositivoBasico dispositivo) {
        this.dispositivos.add(dispositivo);
    }

    public void mostrarInventario() {
        System.out.println("\n--- ZONA: " + nombre.toUpperCase() + " ---");
        for (DispositivoBasico d : dispositivos) {
            d.mostrarEstado(); // Aquí ocurre el polimorfismo
        }
    }
}
