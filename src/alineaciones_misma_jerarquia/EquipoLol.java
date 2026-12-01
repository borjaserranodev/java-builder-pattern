package alineaciones_misma_jerarquia;

import java.util.ArrayList;
import java.util.List;

public class EquipoLol extends Equipo {

    private final List<String> titulares = new ArrayList<>();

    public EquipoLol(){
        super(5,0);
    }

    public void agregarTitular(String posicion, String jugador) {
        titulares.add(posicion + " _ " + jugador);
    }

    @Override
    public String toString() {
        StringBuilder resultado = new StringBuilder("Equipo:\n");

        for (String jugador : titulares){
            resultado.append("  ").append(jugador).append("\n");
        }

        return resultado.toString();
    }
}
