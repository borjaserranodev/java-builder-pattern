package alineaciones_misma_jerarquia;

public class AlineacionBaloncesto implements Alineacion{

    private final EquipoBaloncesto equipo = new EquipoBaloncesto();

    @Override
    public void primeraLinea() {
        System.out.println("Base: jugador 1");
        equipo.agregarTitular("Base", "Jugador 1");
    }

    @Override
    public void segundaLinea() {
        System.out.println("Pivot1: jugador 2. Pivot2: jugador 3");

        equipo.agregarTitular("Pivot1", "Jugador 2");
        equipo.agregarTitular("Pivot2", "Jugador 3");
    }

    @Override
    public void terceraLinea() {
        System.out.println("Alero1: jugador 4. Alero2: jugador 5");

        equipo.agregarTitular("Alero1", "Jugador 4");
        equipo.agregarTitular("Alero2", "Jugador 5");
    }

    @Override
    public void suplentes() {
        System.out.println("Creando suplentes de baloncesto");

        equipo.agregarSuplente("base2");
        equipo.agregarSuplente("pivot2.1");
        equipo.agregarSuplente("pivot2.2");
        equipo.agregarSuplente("alero2.1");
        equipo.agregarSuplente("alero2.2");
    }

    @Override
    public void portero() {
        System.out.println("Baloncesto no tiene portero");
    }

    @Override
    public Equipo generarEquipo() {
        System.out.println("Se ha generado el equipo de basket");
        return equipo;
    }
}
