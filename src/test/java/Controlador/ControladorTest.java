/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Controlador;
import Controlador.Controlador;

/**
 *
 * @author usuario
 */
public class ControladorTest {
    
    public static void main(String[] args) {

        Controlador c = new Controlador();

        c.crearRectangulo(0,0,4,5);

        double area = c.obtenerArea();

        if (area == 20) {
            System.out.println("Integración correcta");
        } else {
            System.out.println("Error en integración");
        }
    }
}
