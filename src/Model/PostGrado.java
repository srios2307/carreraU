package Model;

public class PostGrado extends Estudiante{
    private String temaI;
    private tipoPostGrado postGrado;

    public PostGrado( String name, int document, String program, int semesterC, double promedioA, boolean beca, String temaI, tipoPostGrado postGrado) {
        super(name, document, program, semesterC);
        this.temaI = temaI;
        this.postGrado = postGrado;
    }


    public enum tipoPostGrado {
        Maestria, Doctorado
    }


    public String getTemaI() {
        return temaI;
    }
    public void setTemaI(String temaI) {
        this.temaI = temaI;
    }


    public tipoPostGrado getPostGrado() {
        return postGrado;
    }
    public void setPostGrado(tipoPostGrado postGrado) {
        this.postGrado = postGrado;
    }


}
