/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author usuario
 */
public class PanelDibujo extends JPanel {

    private int x1, y1, x2, y2;

    public void setRectangulo(int x1, int y1, int x2, int y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int ancho = Math.abs(x2 - x1);
        int alto = Math.abs(y2 - y1);

        g.drawRect(Math.min(x1, x2), Math.min(y1, y2), ancho, alto);
    }
}

