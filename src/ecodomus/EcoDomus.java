/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ecodomus;

public class EcoDomus {
    public static void main(String[] args) {
        System.out.println("===== SIMULADOR ECODOMUS: PANEL DE CONTROL =====");

        // SEMANA 1: Fundamentos (Creación de objetos)
        DispositivoBasico foco = new DispositivoBasico("Luz LED Sala");
        DispositivoBasico nevera = new DispositivoBasico("Nevera No-Frost");
        Usuario residente = new Usuario("Estudiante FIET");

        // SEMANA 2: Arquitectura (Casa y Habitaciones)
        Casa hogar = new Casa("Sede Tulcán");
        hogar.adicionarHabitacion(new Habitacion("Sala de estar"));
        hogar.adicionarHabitacion(new Habitacion("Cocina"));

        hogar.obtenerZona(0).instalarDispositivo(foco);
        hogar.obtenerZona(1).instalarDispositivo(nevera);

        // SEMANA 3: Jerarquías y Polimorfismo
        hogar.adicionarHabitacion(new Habitacion("Garaje principal"));
        Habitacion zonaGaraje = hogar.obtenerZona(2);

        Sensor tempGaraje = new Sensor("Termostato", "°C");
        Actuador motorGaraje = new Actuador("Motor Puerta", 800);

        zonaGaraje.instalarDispositivo(tempGaraje);
        zonaGaraje.instalarDispositivo(motorGaraje);

        // Pruebas de polimorfismo
        tempGaraje.registrarLectura(18.5);
        residente.operarDispositivo(motorGaraje); // El usuario opera un Actuador como si fuera un DispositivoBasico

        // REPORTE FINAL (Vinculación dinámica)
        System.out.println("\n==============================================");
        System.out.println("REPORTE DE INVENTARIO FINAL");
        System.out.println("==============================================");
        for (Habitacion zona : hogar.getHabitaciones()) {
            zona.mostrarInventario();
        }
    }
}
