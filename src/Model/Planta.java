package Model;

public class Planta extends Profesor{
    private tipoTiempo timepo;
    private boolean participacionPI;

    public Planta( int identificadorProfesor, String nombreProfesor, int anosXp, String titulo, tipoTiempo tiempo, boolean participacionPI) {
        super(identificadorProfesor,nombreProfesor, anosXp,titulo );
        this. timepo= tiempo;
        this.participacionPI= participacionPI;

    }

    public enum tipoTiempo{
        Parcial,completo
    }

    public tipoTiempo getTimepo() {
        return timepo;
    }
    public void setTimepo(tipoTiempo timepo) {
        this.timepo = timepo;
    }

    public boolean isParticipacionPI() {
        return participacionPI;
    }
    public void setParticipacionPI(boolean participacionPI) {
        this.participacionPI = participacionPI;
    }
}