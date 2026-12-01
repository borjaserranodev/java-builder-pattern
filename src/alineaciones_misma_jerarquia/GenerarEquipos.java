package alineaciones_misma_jerarquia;

public class GenerarEquipos {

    public static void main(String[] args) {

        AlineacionLol roasterLol = new AlineacionLol();
        AlineacionFutbol listaFutbol = new AlineacionFutbol();
        AlineacionBaloncesto listaBasket =
                new AlineacionBaloncesto();

        Entrenador coachLol = new Entrenador(roasterLol);

        System.out.println(
                "\n=====> Diseñado equipo de lol <====="
        );

        Equipo eb = coachLol.decideAlineacion();

        System.out.println(
                "\n=====> Equipo de lol <====="
        );

        System.out.println(eb);

        Entrenador misterFutbol = new Entrenador(listaFutbol);

        System.out.println(
                "\n=====> Diseñado equipo de futbol <====="
        );
        Equipo ef = misterFutbol.decideAlineacion();

        System.out.println(
                "\n=====> Equipo de futbol <====="
        );
        System.out.println(ef);

        Entrenador misterBasket = new Entrenador(listaBasket);

        System.out.println(
                "\n=====> Diseñado equipo de baloncesto <====="
        );

        Equipo el = misterBasket.decideAlineacion();

        System.out.println(
                "\n=====> Equipo de baloncesto <====="
        );
        System.out.println(el);
    }
}
