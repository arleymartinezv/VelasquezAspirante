// Brayan Arley Velásquez Martínez
package dao;

import java.util.ArrayList;
import java.util.List;

import model.Aspirante;
import model.ProgramaAcademico;

public class AspiranteDAO {

    public static List<Aspirante> aspirantes = new ArrayList<>();
    public static List<ProgramaAcademico> programas = new ArrayList<>();

    // Bloque estático para inicializar los programas académicos ofertados con código
    static {
        programas.add(new ProgramaAcademico("001", "Ingeniería de Sistemas"));
        programas.add(new ProgramaAcademico("002", "Ingeniería Industrial"));
        programas.add(new ProgramaAcademico("003", "Matemáticas"));
        programas.add(new ProgramaAcademico("004", "Administración de Empresas"));
        programas.add(new ProgramaAcademico("005", "Derecho"));
        programas.add(new ProgramaAcademico("006", "Ingeniería Telemática"));
    }

    public void registrar(Aspirante aspirante) {
        aspirantes.add(new Aspirante(aspirante));
    }

    public List<Aspirante> listar() {
        return aspirantes;
    }

    public List<ProgramaAcademico> listarProgramas() {
        return programas;
    }

    public Aspirante buscar(String id) {
        for (Aspirante a : aspirantes) {
            if (a.getIdentificacion() != null && a.getIdentificacion().equals(id)) {
                return a;
            }
        }
        return null;
    }

    public ProgramaAcademico buscarProgramaPorCodigo(String codigo) {
        for (ProgramaAcademico p : programas) {
            if (p.getCodigo() != null && p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    public void eliminar(String identificacion) {
        aspirantes.removeIf(a -> a.getIdentificacion() != null
                && a.getIdentificacion().equals(identificacion));
    }

    public void limpiarTodo() {
        aspirantes.clear();
    }
}
