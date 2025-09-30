package Model;

import java.util.ArrayList;
import java.util.Arrays;

public class Materia {
    public int codigo;
    public String nombre;
    public int numeroH;
    public int nuneroC;
    public String semestre;

    public Materia(int codigo, String nombre, int numeroH, int nuneroC, String semestre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.numeroH = numeroH;
        this.nuneroC = nuneroC;
        this.semestre = semestre;
    }


    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumeroH() {
        return numeroH;
    }
    public void setNumeroH(int numeroH) {
        this.numeroH = numeroH;
    }

    public int getNuneroC() {
        return nuneroC;
    }
    public void setNuneroC(int nuneroC) {
        this.nuneroC = nuneroC;
    }

    public String getSemestre() {
        return semestre;
    }
    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

}

