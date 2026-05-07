/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodomus;

public class Sensor extends DispositivoBasico {
    private double valorMedido;
    private String unidadMedida;

    public Sensor(String nombreInicial, String unidadMedida) {
        super(nombreInicial);
        this.valorMedido = 0.0;
        this.unidadMedida = unidadMedida;
    }

    public void registrarLectura(double nuevoValor) {
        this.valorMedido = nuevoValor;
        System.out.println("[SENSOR] " + this.nombre + " registra lectura: " + valorMedido + unidadMedida);
    }

    @Override
    public void mostrarEstado() {
        String estado = estadoEncendido ? "ENCENDIDO" : "APAGADO";
        System.out.println(" >> [S] Sensor: " + this.nombre + "  Estado: " + estado + " Lectura: " + this.valorMedido + this.unidadMedida);
    }
}

