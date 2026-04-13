/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author usuario
 */
import javax.swing.*;
import Controlador.Controlador;

public class Vista extends JFrame {

    private Controlador c = new Controlador();

    public Vista() {

        setTitle("Rectángulo");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton btn = new JButton("Calcular Área");

        btn.addActionListener(e -> {
            c.crearRectangulo(0,0,5,5);
            double area = c.obtenerArea();
            JOptionPane.showMessageDialog(this, "Área: " + area);
        });

        add(btn);
    }
}
