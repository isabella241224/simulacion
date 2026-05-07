/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodomus;

/**
 *
 * @author isabe
 */
public class DispositivoBasico {
    // 1. Atributos
    protected String nombre;
    protected boolean estadoEncendido;

    // 2. CONSTRUCTOR PARAMETRIZADO
    public DispositivoBasico(String nombreInicial) {
        this.nombre = nombreInicial;
        this.estadoEncendido = false;
    }

    // 3. MÉTODOS (comportamiento)
    public String getNombre() {
        return nombre;
    }

    public void encender() {
        this.estadoEncendido = true;
        System.out.println("SISTEMA El DISPOSITIVO" + this.nombre + " ha sido ENCENDIDO.");
    }

    public void apagar() {
        this.estadoEncendido = false;
        System.out.println("SISTEMA El DISPOSITIVO" + this.nombre + " ha sido APAGADO.");
    }

    public void mostrarEstado() {
        String estadoActual = this.estadoEncendido ? "ENCENDIDO" : "APAGADO";
        System.out.println("-> Estado de " + this.nombre + " : " + estadoActual);
    }
}
