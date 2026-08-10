package com.astrea.core;

public class NaveCarga extends NaveEspacial{
    private double cargaActual;
    private double cargaMaxima;

    public NaveCarga(String matricula, String modelo, double combustibleInicial,double capacidadCombustible, double cargaActual, double cargaMaxima) throws AstreaException{
        super(matricula, modelo, combustibleInicial, capacidadCombustible);

        if (cargaActual < 0 || cargaMaxima <=0){
            throw new AstreaException("valores de carga no validos");
        }
        if (cargaActual > cargaMaxima){
            throw new AstreaException("la carga actual no puede superar a la maxima");
        }
        this.cargaActual= cargaActual;
        this.cargaMaxima=cargaMaxima;
    }
    @Override
    public void viajar(double distanciaAñosLuz) throws CombustibleInsuficienteException, AstreaException {
        if (distanciaAñosLuz <= 0) {
            throw new AstreaException("La distancia debe ser mayor a cero");
        }
        double tasaConsumo = 1.5;
        if (this.cargaActual > (this.cargaMaxima * 0.5)) {
            tasaConsumo = 3.0;
        }
        double combustibleNecesario = distanciaAñosLuz * tasaConsumo;
        if (this.combustible < combustibleNecesario) {
            throw new CombustibleInsuficienteException("Combustible insuficiente para el viaje.");
        }
        this.combustible -= combustibleNecesario;
    }



}
