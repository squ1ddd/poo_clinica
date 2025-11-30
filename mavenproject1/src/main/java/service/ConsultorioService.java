package service;

import model.Consultorio;
import repo.ConsultorioRepository;

public class ConsultorioService {

    private ConsultorioRepository repo;

    public ConsultorioService(ConsultorioRepository repo) {
        this.repo = repo;
    }

    public boolean registrarConsultorio(String codigo,
                                        String especialidad,
                                        String estado) {
        if (repo.buscarPorCodigo(codigo) != null) {
            return false;
        }

        Consultorio c = new Consultorio(codigo, especialidad, estado);
        return repo.agregar(c);
    }

    public Consultorio[] listarConsultorios() {
        return repo.obtenerTodos();
    }

    public Consultorio[] listarPorEstado(String estado) {
        return repo.obtenerPorEstado(estado);
    }

    public boolean eliminarConsultorio(String codigo) {
        return repo.eliminarPorCodigo(codigo);
    }

    public Consultorio buscarPorCodigo(String codigo) {
        return repo.buscarPorCodigo(codigo);
    }

    public int getCantidad() {
        return repo.getCantidad();
    }
}
