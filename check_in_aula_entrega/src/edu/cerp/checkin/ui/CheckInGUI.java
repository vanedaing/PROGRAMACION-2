
package edu.cerp.checkin.ui;

import edu.cerp.checkin.logic.SesionService;
import edu.cerp.checkin.model.Inscripcion;

import javax.swing.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;

public class CheckInGUI {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void show(SesionService service) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Check-in Aula (GUI)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(640, 480);
            frame.setLocationRelativeTo(null);

            JPanel form = new JPanel(new GridBagLayout());
            GridBagConstraints gc = new GridBagConstraints();
            gc.insets = new Insets(5,5,5,5);
            gc.fill = GridBagConstraints.HORIZONTAL;

            JTextField txtNombre = new JTextField();
            JTextField txtDocumento = new JTextField();
            JComboBox<String> cbCurso = new JComboBox<>(new String[]{"Prog 1","Prog 2","Base de Datos"});

            gc.gridx=0; gc.gridy=0; form.add(new JLabel("Nombre:"), gc);
            gc.gridx=1; gc.gridy=0; form.add(txtNombre, gc);
            gc.gridx=0; gc.gridy=1; form.add(new JLabel("Documento:"), gc);
            gc.gridx=1; gc.gridy=1; form.add(txtDocumento, gc);
            gc.gridx=0; gc.gridy=2; form.add(new JLabel("Curso:"), gc);
            gc.gridx=1; gc.gridy=2; form.add(cbCurso, gc);

            JButton btnRegistrar = new JButton("Registrar");
            gc.gridx=1; gc.gridy=3; form.add(btnRegistrar, gc);

            DefaultListModel<String> listModel = new DefaultListModel<>();
            JList<String> lst = new JList<>(listModel);
            JScrollPane scroll = new JScrollPane(lst);

            JTextArea txtResumen = new JTextArea(4, 20);
            txtResumen.setEditable(false);
            JScrollPane scrollResumen = new JScrollPane(txtResumen);
            scrollResumen.setBorder(BorderFactory.createTitledBorder("Resumen"));

            JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scroll, scrollResumen);
            split.setResizeWeight(0.7);

            frame.setLayout(new BorderLayout());
            frame.add(form, BorderLayout.NORTH);
            frame.add(split, BorderLayout.CENTER);

            Runnable refrescarLista = () -> {
                listModel.clear();
                for (Inscripcion i : service.listar()) {
                    listModel.addElement(i.getNombre()+" | "+i.getDocumento()+" | "+i.getCurso()+" | "+FMT.format(i.getFechaHora()));
                }
                txtResumen.setText(service.resumen());
            };

            service.cargarDatosDemo();
            refrescarLista.run();

            btnRegistrar.addActionListener(e -> {
                String n = txtNombre.getText();
                String d = txtDocumento.getText();
                String c = (String) cbCurso.getSelectedItem();
                service.registrar(n, d, c);
                txtNombre.setText("");
                txtDocumento.setText("");
                cbCurso.setSelectedIndex(0);
                refrescarLista.run();
            });

            frame.setVisible(true);
        });
    }
}
