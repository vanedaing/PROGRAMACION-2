package edu.cerp.checkin.ui;

import edu.cerp.checkin.logic.SesionService;
import edu.cerp.checkin.model.Inscripcion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {
    private final SesionService servicio;
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"ID", "Nombre", "Curso", "FechaHora"}, 0);
    private final JTable table = new JTable(model);

    private MainWindow(SesionService servicio) {
        super("Check-in Aula (GUI)");
        this.servicio = servicio;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 480);
        setLocationRelativeTo(null);

        JPanel form = new JPanel(new FlowLayout());
        JTextField txtNombre = new JTextField(15);
        JTextField txtCurso = new JTextField(10);
        JButton btnAgregar = new JButton("Agregar");
        form.add(new JLabel("Nombre:"));
        form.add(txtNombre);
        form.add(new JLabel("Curso:"));
        form.add(txtCurso);
        form.add(btnAgregar);

        JScrollPane scroll = new JScrollPane(table);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(form, BorderLayout.NORTH);
        getContentPane().add(scroll, BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> {
            String n = txtNombre.getText().trim();
            String c = txtCurso.getText().trim();
            if (n.isEmpty() || c.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Completa nombre y curso");
                return;
            }
            servicio.agregar(n, c);
            txtNombre.setText("");
            txtCurso.setText("");
            recargarTabla();
        });

        recargarTabla();
    }

    private void recargarTabla() {
        model.setRowCount(0);
        List<Inscripcion> lista = servicio.listar();
        for (Inscripcion i : lista) {
            model.addRow(new Object[]{i.getId(), i.getNombre(), i.getCurso(), i.getFechaHora()});
        }
    }

    public static void launch(SesionService servicio) {
        SwingUtilities.invokeLater(() -> new MainWindow(servicio).setVisible(true));
    }
}
