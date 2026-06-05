/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejercicio1;

/**
 *
 * @author LENOVO
 */
public class Ejecutar1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    
    Figura circulo = new Circulo(5);
    Figura rectangulo = new Rectangulo(4, 6);

    System.out.println("Area del circulo: " + circulo.calcularArea());
    System.out.println("Area del rectangulo: " + rectangulo.calcularArea());

    }
    
}
