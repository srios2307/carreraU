package Model;

public class Practica extends Materia {
    private int muneroHP;
    private int nuneroL;

    public Practica(int codigo, String nombre, int numeroH, int nuneroC, String semestre,int numeroHP, int nuneroL) {
        super(codigo, nombre, numeroH, nuneroC, semestre);
    this.muneroHP = muneroHP;
    this.nuneroL = nuneroL;
    }


    public int getMuneroHP() {
        return muneroHP;
    }
    public void setMuneroHP(int muneroHP) {
        this.muneroHP = muneroHP;
    }

    public int getNuneroL() {
        return nuneroL;
    }
    public void setNuneroL(int nuneroL) {
        this.nuneroL = nuneroL;
    }
}
