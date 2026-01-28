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

    public Mision(String descripcion, int tiempoLimite, int recompensaDinero, int recompensaCreditos) {
        this.descripcion = descripcion;
        this.tipoRequerido = tipoRequerido;
        this.tiempoLimite = tiempoLimite;
        this.recompensaCreditos = recompensaCreditos;
        this.recompensaDinero = recompensaDinero;
    }


    public String getDescripcion() {
        return descripcion;
    }

    public TipoVehiculo getTipoRequerido() {
        return tipoRequerido;
    }

    public int obtenerRecompensaDinero() {
        return recompensaDinero;
    }

    public int obtenerRecompensaCreditos() {return recompensaCreditos;}

    public int obtenerTiempoLimite() {return tiempoLimite;}

    public void iniciarMision(Vehiculo v) {
        this.vehiculoSeleccionado = v;
    }

    public boolean ejecutar() {
        // Implementación simple: si hay un vehículo seleccionado, considerar éxitoso.
        return this.vehiculoSeleccionado != null;
    }
}
