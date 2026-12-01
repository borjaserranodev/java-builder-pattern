package alineaciones_misma_jerarquia;

public class AlineacionLol implements Alineacion {

    private final EquipoLol equipo = new EquipoLol();

    @Override
    public void primeraLinea() {
        System.out.println("Top: jugador 1");
        equipo.agregarTitular("Top", "Jugador 1");
    }

    @Override
    public void segundaLinea() {
        System.out.println("Mid: jugador 2");
        System.out.println("Jungla: jugador 5");

        equipo.agregarTitular("Mid", "Jugador 2");
        equipo.agregarTitular("Jungla", "Jugador 5");
    }

    @Override
    public void terceraLinea(){
        System.out.println("Bot1: jugador 3. Bot2: jugador 4");

        equipo.agregarTitular("ADC", "Jugador 3");
        equipo.agregarTitular("Support", "Jugador 4");
    }

    @Override
    public void suplentes() {
        System.out.println("Lol no tiene suplentes");
    }

    @Override
    public void portero() {
        System.out.println("Lol no tiene portero");
    }

    @Override
    public Equipo generarEquipo() {
        System.out.println("Se ha generado el equipo de Lol");
        return equipo;
    }
}
