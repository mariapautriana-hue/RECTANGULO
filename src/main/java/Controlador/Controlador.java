/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Rectangulo;
/**
 *
 * @author usuario
 */


public class Controlador {

    private Rectangulo r;

    public void crearRectangulo(int x1, int y1, int x2, int y2) {
        r = new Rectangulo(x1, y1, x2, y2);
    }

    public double obtenerArea() {
        return r.calcularArea();
    }

    public void escalar(int valor) {
        r.escalar(valor);
    }

    public boolean verificarPunto(int x, int y) {
        return r.contienePunto(x, y);
    }

    public void moverHorizontal(int u) {
        r.moverHorizontal(u);
    }

    public void moverVertical(int u) {
        r.moverVertical(u);
    }

    public Rectangulo getRectangulo() {
        return r;
    }
}