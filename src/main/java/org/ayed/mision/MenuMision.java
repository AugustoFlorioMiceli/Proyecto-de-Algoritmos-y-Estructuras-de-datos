package org.ayed.mision;

import java.util.Scanner;

public class MenuMision
{
    public void cicloPrincipal(Juego juego, Scanner sc)
    {
        boolean ingreso_valido = true;
        boolean fin = false;
        while (!fin) {
            String opcion = seleccionOpciones(sc);
            if (!opcion.equals("4")) { ingreso_valido = comenzarJuego(opcion, juego);}
            if (opcion.equals("4")) { fin = true;}
            if ( ingreso_valido && !fin && juego.verificarVictoria()) {
                ganaste();
            }
            else if(!fin && ingreso_valido) perdiste();
        }
    }
    public String seleccionOpciones(Scanner sc)
    {
        mostrarDificultades(sc);

        String opcion = sc.nextLine();
        return opcion;
    }
    public boolean comenzarJuego(String opcion, Juego juego)
    {
        boolean ingreso_valido = false;
        if(opcion.equals("1"))
        {
            juego.reiniciarJuego(1000);
            juego.jugar();
            ingreso_valido = true;
        }
        if (opcion.equals("2"))
        {
            juego.reiniciarJuego(500);
            juego.jugar();
            ingreso_valido = true;
        }
        if (opcion.equals("3"))
        {
            juego.reiniciarJuego(250);
            juego.jugar();
            ingreso_valido = true;
        }
        return ingreso_valido;
    }
    public void ganaste()
    {
        String verde  = "\u001B[32m";
        String fincolor  = "\u001B[0m";
        System.out.println(verde + "****************************");
        System.out.println(" ");
        System.out.println("GANASTE");
        System.out.println(" ");
        System.out.println("****************************" + fincolor);
    }

    public void perdiste()
    {
        String rojo  = "\u001B[31m";
        String fincolor  = "\u001B[0m";
        System.out.println(rojo + "****************************");
        System.out.println(" ");
        System.out.println("perdiste");
        System.out.println(" ");
        System.out.println("****************************" + fincolor);
    }
    public void mostrarDificultades(Scanner sc)
    {
        System.out.println("MISIONES:");
        System.out.println("Dificultades: ");
        System.out.println("1. Facil    || tiempo: 1000 seg || recompensa: $1000 y 10 creditos");
        System.out.println("2. Moderada || tiempo: 500 seg || recompensa: $2500 y 20 creditos");
        System.out.println("3. Dificil  || tiempo: 250 seg || recompensa: $7500 y 50 creditos");
        System.out.println("4. Salir");
        System.out.println("Seleccione una dificultad: ");
    }
}
