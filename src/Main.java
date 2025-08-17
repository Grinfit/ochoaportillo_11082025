/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author HP
 */
public class Main {

    // Variable global
    static int totalSegundos;
    
    public static void main(String[] args) {
       // Asignamos un valor mayor a 86,400 segundos
        totalSegundos = 91111; 

        // Llamamos al método de conversión
        convertirSegundos(totalSegundos);
    }
    // Método que convierte segundos a días, horas, minutos y segundos
    public static void convertirSegundos(int segundosTotales) {
        // Variables locales
        int dias = segundosTotales / 86400;
        int horas = (segundosTotales % 86400) / 3600;
        int minutos = (segundosTotales % 3600) / 60;
        int segundosRestantes = segundosTotales % 60;

        // Mostramos el resultado
        System.out.println(segundosTotales + " segundos equivalen a:");
        System.out.println(dias + " día(s), " + horas + " hora(s), " + minutos + " minuto(s) y " + segundosRestantes + " segundos.");
    }
}
