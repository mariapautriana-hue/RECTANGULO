/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;



/**
 *
 * @author usuario
 */
public class RectanguloTest {
    
    public static void main(String[] args) {

        Rectangulo r = new Rectangulo(0, 0, 4, 5);

        // TEST 1
        double areaEsperada = 20;
        double areaReal = r.calcularArea();

        if (areaReal == areaEsperada) {
            System.out.println(" Área correcta");
        } else {
            System.out.println(" Área incorrecta");
        }

        // TEST 2
        boolean esperado = true;
        boolean resultado = r.contienePunto(2, 2);

        if (resultado == esperado) {
            System.out.println("Punto funciona");
        } else {
            System.out.println("Error en contienePunto");
        }

        // TEST 3
        r.moverHorizontal(2);

        if (r.getX1() == 2) {
            System.out.println("Movimiento horizontal OK");
        } else {
            System.out.println(" Error moverHorizontal");
        }
    }
}
