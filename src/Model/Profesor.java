package Model;

public class Profesor {
    public int identificadorProfesor;
    public String nombreProfesor;
    public int anosXp;
    public String titulo;


    public Profesor( int identificadorProfesor, String nombreProfesor, int anosXp, String titulo) {
        this.identificadorProfesor = identificadorProfesor;
        this.nombreProfesor = nombreProfesor;
        this.anosXp= anosXp;
        this.titulo = titulo;
    }
    public int getIdentificadorProfesor() {
        return identificadorProfesor;
    }
    public String getNombreProfesor() {
        return nombreProfesor;
    }

    public int getAnosXp() {
        return anosXp;
    }
    public String getTitulo() {
        return titulo;
    }

    public void setIdentificadorProfesor(int identificadorProfesor) {
        this.identificadorProfesor = identificadorProfesor;
    }
    public void setNombreProfesor(String nombreProfesor) {
        this.nombreProfesor = nombreProfesor;
    }

    public void setAnosXp(int añosXp) {
        this.anosXp = anosXp;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
