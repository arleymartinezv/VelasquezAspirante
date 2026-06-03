// Brayan Arley Velásquez Martínez
package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Aspirante extends Persona implements Serializable {

    private static final long serialVersionUID = 1L;

    private ProgramaAcademico programaAcademico;
    private LocalDate fechaRegistro;

    public Aspirante() {
        super();
    }

    public Aspirante(String identificacion, String nombres, String apellidos,
                     String correo, String telefono, ProgramaAcademico programaAcademico,
                     LocalDate fechaRegistro) {
        super(identificacion, nombres, apellidos, correo, telefono);
        this.programaAcademico = programaAcademico;
        this.fechaRegistro = fechaRegistro;
    }

    /**
     * Constructor tipo DTO: crea una copia a partir de otro Aspirante.
     */
    public Aspirante(Aspirante aspirante) {
        super(aspirante.getIdentificacion(), aspirante.getNombres(),
              aspirante.getApellidos(), aspirante.getCorreo(), aspirante.getTelefono());
        this.programaAcademico = aspirante.getProgramaAcademico();
        this.fechaRegistro = aspirante.getFechaRegistro();
    }

    public ProgramaAcademico getProgramaAcademico() {
        return programaAcademico;
    }

    public void setProgramaAcademico(ProgramaAcademico programaAcademico) {
        this.programaAcademico = programaAcademico;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return "Aspirante [" + super.toString() + ", programaAcademico="
                + (programaAcademico != null ? programaAcademico.getDescripcion() : "N/A")
                + ", fechaRegistro=" + fechaRegistro + "]";
    }
}
