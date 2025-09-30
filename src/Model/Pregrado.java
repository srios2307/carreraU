package Model;

public class Pregrado extends Estudiante {
    private double promedioA;
    private boolean beca;

    public Pregrado(String name, int document, String program, int semesterC, double promedioA, boolean beca) {
        super(name, document, program, semesterC);
        this.promedioA = promedioA;
        this.beca = beca;
    }
    public double getPromedioA() {
        return promedioA;
    }
    public void setPromedioA(double promedioA) {
        this.promedioA = promedioA;
    }
    public boolean getBeca() {
        return beca;
    }
    public void setBeca(boolean beca) {
        this.beca = beca;
    }

}
