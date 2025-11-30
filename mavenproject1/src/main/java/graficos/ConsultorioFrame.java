package graficos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Consultorio;
import service.ConsultorioService;

public class ConsultorioFrame extends JFrame {

    private ConsultorioService consultorioService;

    private JTextField txtCodigo;
    private JTextField txtEspecialidad;
    private JComboBox<String> cbEstado;
    private JTable tblConsultorios;
    private JButton btnRegistrar;

    public ConsultorioFrame(ConsultorioService consultorioService) {
        this.consultorioService = consultorioService;
        initComponents();
        cargarTablaConsultorios();
    }

    private void initComponents() {
        setTitle("Gestión de Consultorios");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel lblCodigo = new JLabel("Código:");
        JLabel lblEspecialidad = new JLabel("Especialidad:");
        JLabel lblEstado = new JLabel("Estado:");

        txtCodigo = new JTextField(10);
        txtEspecialidad = new JTextField(15);
        cbEstado = new JComboBox<>();
        cbEstado.addItem("LIBRE");
        cbEstado.addItem("OCUPADO");

        btnRegistrar = new JButton("Registrar consultorio");
        btnRegistrar.addActionListener(e -> btnRegistrarActionPerformed());

        tblConsultorios = new JTable();
        JScrollPane scroll = new JScrollPane(tblConsultorios);

        JPanel panelForm = new JPanel();
        GroupLayout layout = new GroupLayout(panelForm);
        panelForm.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(
                    layout.createSequentialGroup()
                        .addComponent(lblCodigo)
                        .addComponent(txtCodigo)
                )
                .addGroup(
                    layout.createSequentialGroup()
                        .addComponent(lblEspecialidad)
                        .addComponent(txtEspecialidad)
                )
                .addGroup(
                    layout.createSequentialGroup()
                        .addComponent(lblEstado)
                        .addComponent(cbEstado)
                )
                .addComponent(btnRegistrar)
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGroup(
                    layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblCodigo)
                        .addComponent(txtCodigo)
                )
                .addGroup(
                    layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblEspecialidad)
                        .addComponent(txtEspecialidad)
                )
                .addGroup(
                    layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblEstado)
                        .addComponent(cbEstado)
                )
                .addGap(10)
                .addComponent(btnRegistrar)
        );

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelForm, scroll);
        split.setResizeWeight(0.3);

        getContentPane().add(split);

        pack();
        setLocationRelativeTo(null);
    }

    private void btnRegistrarActionPerformed() {
        String codigo = txtCodigo.getText().trim();
        String especialidad = txtEspecialidad.getText().trim();
        String estado = cbEstado.getSelectedItem().toString();

        if (codigo.isEmpty() || especialidad.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Código y especialidad son obligatorios",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean ok = consultorioService.registrarConsultorio(codigo, especialidad, estado);
        if (!ok) {
            JOptionPane.showMessageDialog(this,
                    "Ya existe un consultorio con este código",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Consultorio registrado correctamente");
            limpiarFormulario();
            cargarTablaConsultorios();
        }
    }

    private void cargarTablaConsultorios() {
        String[] columnas = { "Código", "Especialidad", "Estado" };
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        Consultorio[] consultorios = consultorioService.listarConsultorios();
        if (consultorios != null) {
            for (Consultorio c : consultorios) {
                if (c == null) break;
                Object[] fila = {
                    c.getCodigo(),
                    c.getEspecialidad(),
                    c.getEstado()
                };
                modelo.addRow(fila);
            }
        }

        tblConsultorios.setModel(modelo);
    }

    private void limpiarFormulario() {
        txtCodigo.setText("");
        txtEspecialidad.setText("");
        cbEstado.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        repo.ConsultorioRepository repo = new repo.ConsultorioRepository(50);
        service.ConsultorioService service = new service.ConsultorioService(repo);

        java.awt.EventQueue.invokeLater(() -> {
            new ConsultorioFrame(service).setVisible(true);
        });
    }
}
