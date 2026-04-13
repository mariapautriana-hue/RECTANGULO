/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import javax.swing.*;
import Controlador.Controlador;
import java.awt.*;
/**
 *
 * @author usuario
 */




public class Vista extends JFrame {

    private JTextField txtX1 = new JTextField(5);
    private JTextField txtY1 = new JTextField(5);
    private JTextField txtX2 = new JTextField(5);
    private JTextField txtY2 = new JTextField(5);
    private JTextField txtValor = new JTextField(5);
    private JTextField txtPX = new JTextField(5);
    private JTextField txtPY = new JTextField(5);

    private PanelDibujo panel = new PanelDibujo();
    private Controlador c = new Controlador();

    public Vista() {

        setTitle("Rectángulo");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel arriba = new JPanel();
        arriba.add(new JLabel("X1")); arriba.add(txtX1);
        arriba.add(new JLabel("Y1")); arriba.add(txtY1);
        arriba.add(new JLabel("X2")); arriba.add(txtX2);
        arriba.add(new JLabel("Y2")); arriba.add(txtY2);

        JButton btnCrear = new JButton("Crear");
        JButton btnArea = new JButton("Área");

        arriba.add(btnCrear);
        arriba.add(btnArea);

        JPanel abajo = new JPanel();

        JButton btnEscalar = new JButton("Escalar");
        JButton btnMoverH = new JButton("Mover H");
        JButton btnMoverV = new JButton("Mover V");
        JButton btnPunto = new JButton("Verificar Punto");

        abajo.add(new JLabel("Valor")); abajo.add(txtValor);
        abajo.add(btnEscalar);
        abajo.add(btnMoverH);
        abajo.add(btnMoverV);

        abajo.add(new JLabel("PX")); abajo.add(txtPX);
        abajo.add(new JLabel("PY")); abajo.add(txtPY);
        abajo.add(btnPunto);

        add(arriba, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
        add(abajo, BorderLayout.SOUTH);

        // BOTONES

        btnCrear.addActionListener(e -> {
            int x1 = Integer.parseInt(txtX1.getText());
            int y1 = Integer.parseInt(txtY1.getText());
            int x2 = Integer.parseInt(txtX2.getText());
            int y2 = Integer.parseInt(txtY2.getText());

            c.crearRectangulo(x1, y1, x2, y2);
            panel.setRectangulo(x1, y1, x2, y2);

            JOptionPane.showMessageDialog(this, "Rectángulo creado ✔");
        });

        btnArea.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Área: " + c.obtenerArea());
        });

        btnEscalar.addActionListener(e -> {
            int v = Integer.parseInt(txtValor.getText());
            c.escalar(v);

            var r = c.getRectangulo();
            panel.setRectangulo(r.getX1(), r.getY1(), r.getX2(), r.getY2());
        });

        btnMoverH.addActionListener(e -> {
            int u = Integer.parseInt(txtValor.getText());
            c.moverHorizontal(u);

            var r = c.getRectangulo();
            panel.setRectangulo(r.getX1(), r.getY1(), r.getX2(), r.getY2());
        });

        btnMoverV.addActionListener(e -> {
            int u = Integer.parseInt(txtValor.getText());
            c.moverVertical(u);

            var r = c.getRectangulo();
            panel.setRectangulo(r.getX1(), r.getY1(), r.getX2(), r.getY2());
        });

        btnPunto.addActionListener(e -> {
            int x = Integer.parseInt(txtPX.getText());
            int y = Integer.parseInt(txtPY.getText());

            boolean dentro = c.verificarPunto(x, y);

            JOptionPane.showMessageDialog(this,
                dentro ? "Está dentro ✔" : "No está dentro ❌");
        });
    }
}
