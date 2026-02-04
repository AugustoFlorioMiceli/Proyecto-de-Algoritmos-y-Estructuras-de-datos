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

    /**
     * Constructor de Bonus
     */
    public Bonus()
    {
        Archivos archivos = new Archivos();
        exoticos = new Lista<>();
        archivos.cargarConcecionario(exoticos, "Exotico.csv");
    }

    /**
     * Según la recompensa que se tenga hacer, se le añade al jugador
     * @param num
     * @param jugador
     * @param garaje
     */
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

    /**
     * Elige aleatoriamente un auto exotico que darle al jugador
     * <p><b> Pre: la lista de autos exoticos debe estar cargada
     * <p><b> Post: devuelve un auto exotico
     * @return vehiculo exotico
     */
    public Vehiculo bonusExotico()
    {
        int posauto = (int) (Math.random() * (exoticos.tamanio() - 1) + 1);
        return  exoticos.dato(posauto);
    }

    /**
     * Determina cual va a ser el bonus aleatorio
     * @return recompensa
     */
    public int obtenerBonus()
    {
        int num = bonusAleatorio();
        int recompensa = elergirBonus(num);
        return recompensa;
    }

    /**
     * Elige aleatoriamente un número entre 1 y 7 para elegir le bonus
     * @return numero
     */
    public int bonusAleatorio()
    {
        int num = (int) (Math.random() * (7 - 1 + 1) + 1);
        return num;
    }

    /**
     * Segun el numero recibido determina
     * cual es la recompensa
     * <p><b> Pre: recibe un número válido para recibir la recompensa
     * @param num
     * @return recompensa
     */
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

    /**
     * Según la recompensa que sea entregado, define el mensaje que se le muestra al jugador
     * @param num
     * @return mensaje
     */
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
        else if (num == 20000)
        {
            mensaje = "$20000";
        }
        return mensaje;
    }

}
