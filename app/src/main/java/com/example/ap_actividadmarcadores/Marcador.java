package com.example.ap_actividadmarcadores;

public class Marcador {
    private double latitud;
    private double longitud;
    private String nombre;
    private String descripcion;

    public Marcador(double latitud, double longitud, String nombre, String descripcion) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Getters
    public double getLatitud() { return latitud; }
    public double getLongitud() { return longitud; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
}
