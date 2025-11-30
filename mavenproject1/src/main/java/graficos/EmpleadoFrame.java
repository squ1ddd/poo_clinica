package graficos;

import javax.swing.table.DefaultTableModel;
import model.Empleado;
import model.Medico;
import service.EmpleadoService;

public class EmpleadoFrame extends javax.swing.JFrame {

    private EmpleadoService empleadoService;

    public EmpleadoFrame(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
        initComponents();

        configurarTamanosCampos();

        btnRegistrar.addActionListener(evt -> btnRegistrarActionPerformed(evt));

        cargarTablaEmpleados();
    }

    private void configurarTamanosCampos() {
        txtCodigo.setColumns(10);
        txtNombres.setColumns(15);
        txtApellidos.setColumns(15);
        txtTelefono.setColumns(10);
        txtCargo.setColumns(12);       
        txtEspecialidad.setColumns(15);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtApellidos = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtCargo = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtEspecialidad = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblEmpleados = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Código:");

        jLabel2.setText("Nombres:");

        jLabel3.setText("Apellidos:");

        jLabel4.setText("Teléfono:");

        jLabel5.setText("Colegiatura:");

        jLabel6.setText("Especialidad:");

        btnRegistrar.setText("Registrar");

        tblEmpleados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "Código", "Nombres", "Apellidos", "Cargo", "Especialidad" }
        ));
        jScrollPane1.setViewportView(tblEmpleados);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addGap(18, 18, 18)
                            .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel2)
                            .addGap(18, 18, 18)
                            .addComponent(txtNombres))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel3)
                            .addGap(18, 18, 18)
                            .addComponent(txtApellidos))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel4)
                            .addGap(18, 18, 18)
                            .addComponent(txtTelefono))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel5)
                            .addGap(18, 18, 18)
                            .addComponent(txtCargo))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel6)
                            .addGap(18, 18, 18)
                            .addComponent(txtEspecialidad)))
                    .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtCargo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtEspecialidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(btnRegistrar)))
                .addContainerGap())
        );

        pack();
    }

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {                                             
        String codigo = txtCodigo.getText().trim();
        String nombres = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String numeroColegiatura = txtCargo.getText().trim();    
        String especialidad = txtEspecialidad.getText().trim();

        if (codigo.isEmpty() || nombres.isEmpty() || especialidad.isEmpty() || numeroColegiatura.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Código, nombres, especialidad y colegiatura son obligatorios");
            return;
        }

        String dni = javax.swing.JOptionPane.showInputDialog(this, "Ingrese DNI del médico:");
        if (dni == null || dni.trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "El DNI es obligatorio");
            return;
        }

        String email = javax.swing.JOptionPane.showInputDialog(this, "Ingrese email del médico:");
        if (email == null || email.trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "El email es obligatorio");
            return;
        }

        boolean ok = empleadoService.registrarMedico(
                dni, nombres, apellidos, telefono, email,
                codigo, especialidad, numeroColegiatura
        );

        if (!ok) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Ya existe un empleado con este código",
                    "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Médico registrado correctamente");
            limpiarFormulario();
            cargarTablaEmpleados();
        }
    }

    private void cargarTablaEmpleados() {
        String[] columnas = { "Código", "Nombres", "Apellidos", "Cargo", "Especialidad" };
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        Empleado[] empleados = empleadoService.listarEmpleados();
        if (empleados != null) {
            for (Empleado e : empleados) {
                if (e == null) break;

                String especialidad = "";
                if (e instanceof Medico) {
                    especialidad = ((Medico) e).getEspecialidad();
                }

                Object[] fila = {
                    e.getCodigoEmpleado(),
                    e.getNombres(),
                    e.getApellidos(),
                    e.getRol(),
                    especialidad
                };
                modelo.addRow(fila);
            }
        }

        tblEmpleados.setModel(modelo);
    }

    private void limpiarFormulario() {
        txtCodigo.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtCargo.setText("");
        txtEspecialidad.setText("");
    }

    public static void main(String[] args) {
        repo.EmpleadoRepository repo = new repo.EmpleadoRepository(50);
        service.EmpleadoService service = new service.EmpleadoService(repo);

        java.awt.EventQueue.invokeLater(() -> {
            new EmpleadoFrame(service).setVisible(true);
        });
    }

    private javax.swing.JButton btnRegistrar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblEmpleados;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtCargo;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtEspecialidad;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtTelefono;
}
