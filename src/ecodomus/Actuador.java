/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodomus;

public class Actuador extends DispositivoBasico {
    private int consumoWatts;

    public Actuador(String nombreInicial, int consumoWatts) {
        super(nombreInicial);
        this.consumoWatts = consumoWatts;
    }

    @Override
    public void encender() {
        super.encender(); // Hace lo del padre (cambia estado)
        System.out.println("  -> [ADVERTENCIA] Consumo energético subiendo en " + consumoWatts + "W.");
    }

    @Override
    public void mostrarEstado() {
        String estado = estadoEncendido ? "ENCENDIDO" : "APAGADO";
        System.out.println(" >> [A] Actuador: " + this.nombre + "  Estado: " + estado + "  Consumo: " + this.consumoWatts + "W");
    }
}