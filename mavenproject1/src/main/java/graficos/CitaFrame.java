package graficos;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import model.Cita;
import model.Consultorio;
import model.Medico;
import model.Paciente;
import service.AgendaService;
import service.ConsultorioService;
import service.EmpleadoService;
import service.PacienteService;

public class CitaFrame extends JFrame {

    private AgendaService agendaService;
    private PacienteService pacienteService;
    private EmpleadoService empleadoService;
    private ConsultorioService consultorioService;

    private JComboBox<Paciente> cbPaciente;
    private JComboBox<Medico> cbMedico;
    private JComboBox<Consultorio> cbConsultorio;
    private JTextField txtFecha;  
    private JTextField txtHora;  
    private JComboBox<String> cbModalidad;
    private JButton btnCrear;
    private JTable tblCitas;

    public CitaFrame(AgendaService agendaService,
                     PacienteService pacienteService,
                     EmpleadoService empleadoService,
                     ConsultorioService consultorioService) {

        this.agendaService = agendaService;
        this.pacienteService = pacienteService;
        this.empleadoService = empleadoService;
        this.consultorioService = consultorioService;

        initComponents();
        cargarPacientes();
        cargarMedicos();
        cargarConsultorios();
        cargarModalidades();
        cargarTablaCitas();
    }

    private void initComponents() {
        setTitle("Gestión de Citas");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel lblPaciente = new JLabel("Paciente:");
        JLabel lblMedico = new JLabel("Médico:");
        JLabel lblConsultorio = new JLabel("Consultorio:");
        JLabel lblFecha = new JLabel("Fecha (AAAA-MM-DD):");
        JLabel lblHora = new JLabel("Hora (HH:MM):");
        JLabel lblModalidad = new JLabel("Modalidad:");

        cbPaciente = new JComboBox<>();
        cbMedico = new JComboBox<>();
        cbConsultorio = new JComboBox<>();
        txtFecha = new JTextField(10);
        txtHora = new JTextField(5);
        cbModalidad = new JComboBox<>();

        btnCrear = new JButton("Crear cita");
        btnCrear.addActionListener(e -> btnCrearCitaActionPerformed());

        tblCitas = new JTable();
        JScrollPane scroll = new JScrollPane(tblCitas);

        JPanel panelForm = new JPanel();
        GroupLayout layout = new GroupLayout(panelForm);
        panelForm.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblPaciente)
                    .addComponent(cbPaciente))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblMedico)
                    .addComponent(cbMedico))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblConsultorio)
                    .addComponent(cbConsultorio))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblFecha)
                    .addComponent(txtFecha))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblHora)
                    .addComponent(txtHora))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblModalidad)
                    .addComponent(cbModalidad))
                .addComponent(btnCrear)
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPaciente)
                    .addComponent(cbPaciente))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMedico)
                    .addComponent(cbMedico))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(lblConsultorio)
                    .addComponent(cbConsultorio))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFecha)
                    .addComponent(txtFecha))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHora)
                    .addComponent(txtHora))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(lblModalidad)
                    .addComponent(cbModalidad))
                .addGap(10)
                .addComponent(btnCrear)
        );

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelForm, scroll);
        split.setResizeWeight(0.4);

        getContentPane().add(split);

        pack();
        setLocationRelativeTo(null);
    }


    private void cargarPacientes() {
        cbPaciente.removeAllItems();
        Paciente[] pacientes = pacienteService.listarPacientes();
        if (pacientes != null) {
            for (Paciente p : pacientes) {
                if (p == null) break;
                cbPaciente.addItem(p);
            }
        }
    }

    private void cargarMedicos() {
        cbMedico.removeAllItems();
        Medico[] medicos = empleadoService.listarMedicos();
        if (medicos != null) {
            for (Medico m : medicos) {
                if (m == null) break;
                cbMedico.addItem(m);
            }
        }
    }

    private void cargarConsultorios() {
        cbConsultorio.removeAllItems();
        Consultorio[] consultorios = consultorioService.listarConsultorios();
        if (consultorios != null) {
            for (Consultorio c : consultorios) {
                if (c == null) break;
                cbConsultorio.addItem(c);
            }
        }
    }

    private void cargarModalidades() {
        cbModalidad.removeAllItems();
        cbModalidad.addItem("PRESENCIAL");
        cbModalidad.addItem("VIRTUAL");
    }


    private void btnCrearCitaActionPerformed() {
        Paciente paciente = (Paciente) cbPaciente.getSelectedItem();
        Medico medico = (Medico) cbMedico.getSelectedItem();
        Consultorio consultorio = (Consultorio) cbConsultorio.getSelectedItem();
        String fechaStr = txtFecha.getText().trim();
        String horaStr = txtHora.getText().trim();
        String modalidad = (String) cbModalidad.getSelectedItem();

        if (paciente == null || medico == null || consultorio == null) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar paciente, médico y consultorio",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            LocalDate fecha = LocalDate.parse(fechaStr);     
            LocalTime hora = LocalTime.parse(horaStr);     
            LocalDateTime fechaHora = LocalDateTime.of(fecha, hora);

            Cita nueva = agendaService.crearCita(
                    fechaHora,
                    modalidad,
                    paciente,
                    medico,
                    consultorio
            );

            if (nueva == null) {
                JOptionPane.showMessageDialog(this,
                        "No se pudo crear la cita (conflicto de horario o capacidad llena)",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Cita creada correctamente",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarTablaCitas();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Fecha u hora inválida. Ejemplos:\nFecha: 2025-11-30\nHora: 14:30",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void cargarTablaCitas() {
        String[] columnas = {
            "ID", "Paciente", "Médico", "Consultorio",
            "Fecha", "Hora", "Modalidad", "Estado"
        };

        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        Cita[] citas = agendaService.listarTodasLasCitas();
        if (citas != null) {
            for (Cita c : citas) {
                if (c == null) break;

                String nombrePaciente = c.getPaciente() != null
                        ? c.getPaciente().getNombres() + " " + c.getPaciente().getApellidos()
                        : "";
                String nombreMedico = c.getMedico() != null
                        ? c.getMedico().getNombres() + " " + c.getMedico().getApellidos()
                        : "";
                String codConsultorio = c.getConsultorio() != null
                        ? c.getConsultorio().getCodigo()
                        : "";

                Object[] fila = {
                    c.getIdCita(),
                    nombrePaciente,
                    nombreMedico,
                    codConsultorio,
                    c.getFechaHora().toLocalDate(),
                    c.getFechaHora().toLocalTime(),
                    c.getModalidad(),
                    c.getEstado()
                };
                modelo.addRow(fila);
            }
        }

        tblCitas.setModel(modelo);
    }


    public static void main(String[] args) {
        repo.PacienteRepository pacRepo = new repo.PacienteRepository(50);
        repo.EmpleadoRepository empRepo = new repo.EmpleadoRepository(50);
        repo.ConsultorioRepository consRepo = new repo.ConsultorioRepository(50);
        repo.CitaRepository citaRepo = new repo.CitaRepository(200);

        service.PacienteService pacService = new service.PacienteService(pacRepo);
        service.EmpleadoService empService = new service.EmpleadoService(empRepo);
        service.ConsultorioService consService = new service.ConsultorioService(consRepo);
        service.AgendaService agendaService = new service.AgendaService(citaRepo);


        java.awt.EventQueue.invokeLater(() -> {
            new CitaFrame(agendaService, pacService, empService, consService).setVisible(true);
        });
    }
}
