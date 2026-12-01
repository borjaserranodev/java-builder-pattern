package alineaciones_misma_jerarquia;

public class AlineacionFutbol implements Alineacion {

    private final EquipoFutbol equipo = new EquipoFutbol();

    @Override
    public void primeraLinea(){
        System.out.println("Linea de defensas");

        for (int i = 1; i <=4; i++){
            equipo.agregarTitular("Defensa " + i, "Jugador "+ i);
        }
    }

    @Override
    public void segundaLinea(){
        System.out.println("Linea de centros");

        for(int i = 5; i <= 7; i++) {
            equipo.agregarTitular("Centro "+ (i - 4), "Jugador " + i);
        }
    }

    @Override
    public void terceraLinea(){
        System.out.println("Linea de delanteros");

        for(int i = 8; i <= 10; i++){
            equipo.agregarTitular("Delantero "+ (i - 7), "Jugador " + i);
        }
    }

    @Override
    public void suplentes(){
        System.out.println("Creando suplentes de futbol");

        equipo.agregarSuplente("Portero 2");

        for (int i = 11; i <= 20; i++){
            equipo.agregarSuplente("Jugador " + i);
        }
    }

    @Override
    public void portero(){
        System.out.println("Creando portero");
        equipo.agregarTitular("Portero", "Portero 1");
    }

    @Override
    public Equipo generarEquipo() {
        System.out.println("Se ha generado el equipo de futbol");
        return equipo;
    }
}
