package alineaciones_misma_jerarquia;

public class Entrenador {

    private final Alineacion alineacion;

    public Entrenador(Alineacion alineacion) {
        this.alineacion = alineacion;
    }

    public Equipo decideAlineacion() {
        alineacion.primeraLinea();
        alineacion.segundaLinea();
        alineacion.terceraLinea();
        alineacion.suplentes();
        alineacion.portero();

        return alineacion.generarEquipo();
    }
}
