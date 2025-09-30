package Model;

public class Catedra extends Profesor {
    private int nuneroH;
    private boolean TOEmpresa;

    public Catedra(int identificadorProfesor, String nombreProfesor, int anosXp, String titulo, int nuneroH, boolean TOEmpresa) {
    super(identificadorProfesor,nombreProfesor, anosXp,titulo );
    this.nuneroH = nuneroH;
    this.TOEmpresa = TOEmpresa;
    }

    public int getNuneroH() {
        return nuneroH;
    }
    public void setNuneroH(int nuneroH) {
        this.nuneroH = nuneroH;
    }

    public boolean getTOEmpresa() {
        return TOEmpresa;
    }
    public void setTOEmpresa(boolean TOEmpresa) {
        this.TOEmpresa = TOEmpresa;
    }
}
