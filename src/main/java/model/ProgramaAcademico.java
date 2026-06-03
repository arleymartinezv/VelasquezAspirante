// Brayan Arley Velásquez Martínez
package model;

import java.io.Serializable;

public class ProgramaAcademico implements Serializable {

    private static final long serialVersionUID = 1L;

    private String codigo;
    private String nombrePrograma;

    public ProgramaAcademico() {
        super();
    }

    public ProgramaAcademico(String codigo, String nombrePrograma) {
        super();
        this.codigo = codigo;
        this.nombrePrograma = nombrePrograma;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombrePrograma() {
        return nombrePrograma;
    }

    public void setNombrePrograma(String nombrePrograma) {
        this.nombrePrograma = nombrePrograma;
    }

    /** Retorna la representación con código, ej: 001 - Ingeniería de Sistemas */
    public String getDescripcion() {
        return codigo + " - " + nombrePrograma;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombrePrograma;
    }
}
