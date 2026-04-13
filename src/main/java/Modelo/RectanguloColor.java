/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author usuario
 */
public class RectanguloColor extends Rectangulo {

    private String color;

    public RectanguloColor(int x1, int y1, int x2, int y2, String color) {
        super(x1, y1, x2, y2);
        this.color = color;
    }
//sobre escritura
    @Override
    public String toString() {
        return "Rectángulo de color: " + color;
    }
}
 
