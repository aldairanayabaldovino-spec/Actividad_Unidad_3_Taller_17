/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejercicio2;

/**
 *
 * @author LENOVO
 */
public class Ejecutar2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        CuentaBancaria cuenta = new CuentaAhorros(1000);

        cuenta.depositar(500);
        cuenta.retirar(200);
        cuenta.mostrarSaldo();

    }
    
}
