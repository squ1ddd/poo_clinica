package service;

import model.Empleado;
import model.Medico;
import repo.EmpleadoRepository;

public class EmpleadoService {

    private EmpleadoRepository empleadoRepo;

    public EmpleadoService(EmpleadoRepository empleadoRepo) {
        this.empleadoRepo = empleadoRepo;
    }

    public boolean registrarMedico(
            String dni,
            String nombres,
            String apellidos,
            String telefono,
            String email,
            String codigoEmpleado,
            String especialidad,
            String numeroColegiatura
    ) {
        if (empleadoRepo.buscarPorCodigo(codigoEmpleado) != null) {
            return false;
        }

        Medico m = new Medico(
                dni,
                nombres,
                apellidos,
                telefono,
                email,
                codigoEmpleado,
                especialidad,
                numeroColegiatura
        );

        return empleadoRepo.agregar(m);
    }

    public Empleado[] listarEmpleados() {
        return empleadoRepo.obtenerTodos();
    }

    public Medico[] listarMedicos() {
        return empleadoRepo.obtenerMedicos();
    }

    public Empleado buscarEmpleado(String codigoEmpleado) {
        return empleadoRepo.buscarPorCodigo(codigoEmpleado);
    }

    public boolean eliminarEmpleado(String codigoEmpleado) {
        return empleadoRepo.eliminarPorCodigo(codigoEmpleado);
    }

    public int getCantidad() {
        return empleadoRepo.getCantidad();
    }
}
