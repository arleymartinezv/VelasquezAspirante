// Brayan Arley Velásquez Martínez
package bean;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import dao.AspiranteDAO;
import model.Aspirante;
import model.ProgramaAcademico;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named("aspiranteBean")
@SessionScoped
public class AspiranteBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Aspirante aspirante;
    private AspiranteDAO aspiranteDAO;
    private List<Aspirante> listaAspirantes;
    private List<ProgramaAcademico> programas;
    private String mensaje;
    private String programaSeleccionado;

    @PostConstruct
    public void init() {
        aspirante = new Aspirante();
        aspiranteDAO = new AspiranteDAO();
        programas = aspiranteDAO.listarProgramas();
        listaAspirantes = new ArrayList<>();
        mensaje = "";
        programaSeleccionado = "";
    }

    // Se ejecuta al abrir el formulario (GET inicial, no en postback):
    // limpia el formulario y el mensaje para no arrastrar el del registro anterior.
    public void prepararRegistro() {
        aspirante = new Aspirante();
        programaSeleccionado = "";
        mensaje = "";
    }

    public String registrar() {
        // Buscar el programa académico por código seleccionado
        ProgramaAcademico programa = aspiranteDAO.buscarProgramaPorCodigo(programaSeleccionado);
        aspirante.setProgramaAcademico(programa);

        // Fecha de registro: se usa la fecha actual del sistema
        aspirante.setFechaRegistro(LocalDate.now());

        // Registrar en el DAO
        aspiranteDAO.registrar(aspirante);

        mensaje = "Aspirante " + aspirante.getNombres() + " " + aspirante.getApellidos()
                + " registrado exitosamente.";

        System.out.println("Registro exitoso: " + aspirante.toString());

        // Reiniciar el formulario
        aspirante = new Aspirante();
        programaSeleccionado = "";

        return null;
    }

    public String eliminar(String identificacion) {
        aspiranteDAO.eliminar(identificacion);
        listaAspirantes = aspiranteDAO.listar();
        return null;
    }

    public String limpiarTodo() {
        aspiranteDAO.limpiarTodo();
        listaAspirantes = new ArrayList<>();
        return null;
    }

    // ================ GETTERS Y SETTERS ================

    public Aspirante getAspirante() {
        return aspirante;
    }

    public void setAspirante(Aspirante aspirante) {
        this.aspirante = aspirante;
    }

    public AspiranteDAO getAspiranteDAO() {
        return aspiranteDAO;
    }

    public void setAspiranteDAO(AspiranteDAO aspiranteDAO) {
        this.aspiranteDAO = aspiranteDAO;
    }

    public List<Aspirante> getListaAspirantes() {
        listaAspirantes = aspiranteDAO.listar();
        return listaAspirantes;
    }

    public void setListaAspirantes(List<Aspirante> listaAspirantes) {
        this.listaAspirantes = listaAspirantes;
    }

    public List<ProgramaAcademico> getProgramas() {
        return programas;
    }

    public void setProgramas(List<ProgramaAcademico> programas) {
        this.programas = programas;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getProgramaSeleccionado() {
        return programaSeleccionado;
    }

    public void setProgramaSeleccionado(String programaSeleccionado) {
        this.programaSeleccionado = programaSeleccionado;
    }
}
