package Model;

public class Estudiante {
    private int identifier;
    private String name;
    private int document;
    private String program;
    private int semesterC;

    public Estudiante( String name, int document, String program, int semesterC) {
        this.name = name;
        this.document = document;
        this.program = program;
        this.semesterC = semesterC;
    }


    public int getIdentifier() {
        return identifier;
    }
    public void setIdentifier(int identifier) {
        this.identifier = identifier;
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }


    public int getDocument() {
        return document;
    }
    public void setDocument(int document) {
        this.document = document;
    }


    public String getProgram() {
        return program;
    }
    public void setProgram(String program) {
        this.program = program;
    }


    public int getSemesterC() {
        return semesterC;
    }
    public void setSemesterC(int semesterC) {
        this.semesterC = semesterC;
    }


}
