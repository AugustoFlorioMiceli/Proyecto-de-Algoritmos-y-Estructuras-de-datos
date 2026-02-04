package org.ayed.mision;

import org.ayed.gta.TipoVehiculo;
import org.ayed.gta.Vehiculo;

public class Mision {

    private String descripcion;
    private TipoVehiculo tipoRequerido;
    private int tiempoLimite;
    private int recompensaDinero;
    private int recompensaCreditos;
    private Vehiculo vehiculoSeleccionado;

    /**
     * Constructor de mision
     */
    public Mision(String descripcion, int tiempoLimite, int recompensaDinero, int recompensaCreditos, TipoVehiculo tipoRequerido) {
        this.descripcion = descripcion;
        this.tipoRequerido = tipoRequerido;
        this.tiempoLimite = tiempoLimite;
        this.recompensaCreditos = recompensaCreditos;
        this.recompensaDinero = recompensaDinero;
    }


    /**
     * devuelve la descripciom
     * <p><b>Pre:: descripcion tiene que estar inicializada
     * @return Descripcion
     */
    public String obtenerDescripcion() {
        return descripcion;
    }

    /**
     * Devuelve el tipo requerido
     * <p><b>Pre:: tipoRequerido tiene que estar inicializada
     * @return Tipo de vehículo requerido para la mision
     */
    public TipoVehiculo obtenerTipoRequerido() {
        return tipoRequerido;
    }

    /**
     * Devuelve la recompensaDinero
     * <p><b>Pre: recompensaDinero tiene que estar inicializada
     * @return recompensaDinero
     */
    public int obtenerRecompensaDinero() {
        return recompensaDinero;
    }

    /**
     * Devuelve la recompensaCrediot
     * <p><b>Pre:: recompensaCreditos tiene que estar inicializada
     * @return recompensaCreditos
     */
    public int obtenerRecompensaCreditos() {return recompensaCreditos;}

    /**
     * Devuelve el tiempoLimite
     * <p><b>Pre: timepolimite debe estar inicializada
     * @return el tiempo limite de la mision
     */
    public int obtenerTiempoLimite() {return tiempoLimite;}


    }
