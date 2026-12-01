package alineaciones_misma_jerarquia;

import java.util.ArrayList;
import java.util.List;

public class EquipoBaloncesto extends Equipo {

    private final List<String> titulares = new ArrayList<>();
    private final List<String> suplentes = new ArrayList<>();

    public EquipoBaloncesto() {
        super(5, 5);
    }

    public void agregarTitular(String posicion, String jugador) {
        titulares.add(posicion + " _ " + jugador);
    }

    public void agregarSuplente(String jugador) {
        suplentes.add(jugador);
    }

    @Override
    public String toString() {
        StringBuilder resultado = new StringBuilder();

        resultado.append("El equipo titular es el siguiente:\n");

        for (String jugador : titulares) {
            resultado.append("  ").append(jugador).append("\n");
        }
        resultado.append("El equipo suplente es el siguiente:\n");
        for (String jugador : suplentes) {
            resultado.append("  ").append(jugador).append("\n");
        }

        return resultado.toString();
    }
}
