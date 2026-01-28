package org.ayed.mision;

import org.ayed.archivos.Archivos;
import org.ayed.gta.Garaje;
import org.ayed.gta.Jugador;
import org.ayed.gta.TipoVehiculo;
import org.ayed.gta.Vehiculo;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.vector.Vector;

public class Bonus {
    Lista<org.ayed.gta.Vehiculo> exoticos;

    public Bonus()
    {
        Archivos archivos = new Archivos();
        exoticos = new Lista<>();
        archivos.cargarConcecionario(exoticos, "Exotico.csv");
    }

    public void añadirBonus(int num, Jugador jugador, Garaje garaje) {
        if (num == 0)
        {
            Vehiculo vehiculo = bonusExotico();
            garaje.agregarVehiculo(vehiculo);
        }
        else if (num == 25) {
            garaje.agregarCreditos(25);
        }
        else if (num == 2000) {
            jugador.ganarDinero(2000);
        }
    }

    public Vehiculo bonusExotico()
    {
        int posauto = (int) (Math.random() * (exoticos.tamanio() - 1) + 1);
        return  exoticos.dato(posauto);
    }

    public int obtenerBonus()
    {
        int num = bonusAleatorio();
        int recompensa = elergirBonus(num);
        return recompensa;
    }

    public int bonusAleatorio()
    {
        int num = (int) (Math.random() * (7 - 1 + 1) + 1);
        return num;
    }

    public int elergirBonus(int num)
    {
        int recompensa = 0;
        if ( 1 < num && num <= 5)
        {
            recompensa = 25;
        }
        else if ( 5 < num && num <= 7 )
        {
            recompensa = 2000;
        }
        return recompensa;
    }

    public String mensajeBonus(int num)
    {
        String mensaje = "";
        if  (num == 0)
        {
            mensaje = "auto exotico al azar";
        }
        else if (num == 25)
        {
            mensaje = " 25 Creditos";
        }
        else if (num == 2000)
        {
            mensaje = "$2000";
        }
        return mensaje;
    }

}
