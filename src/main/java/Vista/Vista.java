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
import java.awt.*;

public class Vista  extends JFrame {

    private JTextField txtX1 = new JTextField(5);
    private JTextField txtY1 = new JTextField(5);
    private JTextField txtX2 = new JTextField(5);
    private JTextField txtY2 = new JTextField(5);

    private Controlador c = new Controlador();

    public Vista() {

        setTitle("Rectángulo");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("X1:")); add(txtX1);
        add(new JLabel("Y1:")); add(txtY1);
        add(new JLabel("X2:")); add(txtX2);
        add(new JLabel("Y2:")); add(txtY2);

        JButton btnCrear = new JButton("Crear");
        JButton btnArea = new JButton("Área");

        add(btnCrear);
        add(btnArea);

        btnCrear.addActionListener(e -> {
            int x1 = Integer.parseInt(txtX1.getText());
            int y1 = Integer.parseInt(txtY1.getText());
            int x2 = Integer.parseInt(txtX2.getText());
            int y2 = Integer.parseInt(txtY2.getText());

            c.crearRectangulo(x1, y1, x2, y2);

            JOptionPane.showMessageDialog(this, "Rectángulo creado ✔");
        });

        btnArea.addActionListener(e -> {
            double area = c.obtenerArea();
            JOptionPane.showMessageDialog(this, "Área: " + area);
        });
    }
}
