package alineaciones_misma_jerarquia;

public class Equipo {
    public int num_titulares;
    public int num_suplentes;

    public Equipo(int titulares, int suplentes) {
        this.num_titulares = titulares;
        this.num_suplentes = suplentes;
    }

    @Override
    public String toString() {
        return "Titulares: " + num_titulares + "\nSuplentes: " + num_suplentes;
    }
}
