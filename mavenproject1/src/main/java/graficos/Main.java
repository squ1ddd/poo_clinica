package graficos;

import repo.*;
import service.*;

import javax.swing.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import model.Paciente;
import model.Medico;
import model.Consultorio;

public class Main {

    public static void main(String[] args) {

        PacienteRepository pacienteRepo = new PacienteRepository(100);
        EmpleadoRepository empleadoRepo = new EmpleadoRepository(100);
        ConsultorioRepository consultorioRepo = new ConsultorioRepository(50);
        CitaRepository citaRepo = new CitaRepository(200);

        // -------------------------
        // 2. CREACIÓN DE SERVICIOS
        // -------------------------
        PacienteService pacienteService = new PacienteService(pacienteRepo);
        EmpleadoService empleadoService = new EmpleadoService(empleadoRepo);
        ConsultorioService consultorioService = new ConsultorioService(consultorioRepo);
        AgendaService agendaService = new AgendaService(citaRepo);


        pacienteService.registrarPaciente(
                "12345678", "Ana", "Lopez",
                "999111222", "ana@example.com",
                LocalDate.of(1990, 5, 10),
                "F", "Maria Lopez"
        );

        pacienteService.registrarPaciente(
                "87654321", "Carlos", "Perez",
                "988777666", "carlos@example.com",
                LocalDate.of(1985, 3, 22),
                "M", "Jose Perez"
        );

        empleadoService.registrarMedico(
                "44556677", "Luis", "Ramirez",
                "911223344", "luis.medico@example.com",
                "MED001", "Cardiología", "COL-1001"
        );

        empleadoService.registrarMedico(
                "99887766", "Elena", "Gomez",
                "933445566", "elena.medica@example.com",
                "MED002", "Pediatría", "COL-1002"
        );

        consultorioService.registrarConsultorio(
                "CONS-01", "Cardiología", "LIBRE"
        );

        consultorioService.registrarConsultorio(
                "CONS-02", "Pediatría", "LIBRE"
        );

        Paciente[] pacientesDemo = pacienteService.listarPacientes();
        Medico[] medicosDemo = empleadoService.listarMedicos();
        Consultorio[] consultoriosDemo = consultorioService.listarConsultorios();

        if (pacientesDemo != null && pacientesDemo.length > 0 &&
            medicosDemo != null && medicosDemo.length > 0 &&
            consultoriosDemo != null && consultoriosDemo.length > 0) {

            Paciente p1 = pacientesDemo[0];
            Medico m1 = medicosDemo[0];
            Consultorio c1 = consultoriosDemo[0];

            LocalDateTime fh1 = LocalDateTime.of(
                    LocalDate.now().plusDays(1),
                    LocalTime.of(9, 0)
            );

            agendaService.crearCita(
                    fh1,
                    "PRESENCIAL",
                    p1,
                    m1,
                    c1
            );

            if (pacientesDemo.length > 1 && medicosDemo.length > 1) {
                Paciente p2 = pacientesDemo[1];
                Medico m2 = medicosDemo[1];
                Consultorio c2 = consultoriosDemo[Math.min(1, consultoriosDemo.length - 1)];

                LocalDateTime fh2 = LocalDateTime.of(
                        LocalDate.now().plusDays(1),
                        LocalTime.of(10, 30)
                );

                agendaService.crearCita(
                        fh2,
                        "VIRTUAL",
                        p2,
                        m2,
                        c2
                );
            }
        }

        SwingUtilities.invokeLater(() -> {
            JFrame menu = new JFrame("Sistema de Gestión - Clínica Médica");
            menu.setSize(400, 300);
            menu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            menu.setLocationRelativeTo(null);

            JButton btnPacientes = new JButton("Gestión de Pacientes");
            JButton btnMedicos = new JButton("Gestión de Médicos");
            JButton btnConsultorios = new JButton("Gestión de Consultorios");
            JButton btnCitas = new JButton("Gestión de Citas");

            btnPacientes.addActionListener(e ->
                    new PacienteFrame(pacienteService).setVisible(true)
            );

            btnMedicos.addActionListener(e ->
                    new EmpleadoFrame(empleadoService).setVisible(true)
            );

            btnConsultorios.addActionListener(e ->
                    new ConsultorioFrame(consultorioService).setVisible(true)
            );

            btnCitas.addActionListener(e ->
                    new CitaFrame(
                            agendaService,
                            pacienteService,
                            empleadoService,
                            consultorioService
                    ).setVisible(true)
            );

            JPanel panel = new JPanel();
            panel.setLayout(new java.awt.GridLayout(4, 1, 10, 10));
            panel.add(btnPacientes);
            panel.add(btnMedicos);
            panel.add(btnConsultorios);
            panel.add(btnCitas);

            menu.add(panel);
            menu.setVisible(true);
        });
    }
}
