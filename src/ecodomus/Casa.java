/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodomus;
import java.util.ArrayList;

public class Casa {
    private String direccion;
    private ArrayList<Habitacion> habitaciones;

    public Casa(String direccion) {
        this.direccion = direccion;
        this.habitaciones = new ArrayList<>();
    }

    public void adicionarHabitacion(Habitacion zona) {
        this.habitaciones.add(zona);
        System.out.println("[SISTEMA] Nueva zona registrada: " + zona.getClass());
    }

    public Habitacion obtenerZona(int indice) {
        return habitaciones.get(indice);
    }

    public ArrayList<Habitacion> getHabitaciones() { return habitaciones; }
}
