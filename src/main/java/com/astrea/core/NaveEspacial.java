package com.astrea.core;

public abstract class NaveEspacial {
    protected String matricula;
    protected String modelo;
    protected double combustible;
    protected double capacidadCombustible;

    public NaveEspacial(String matricula, String modelo, double combustibleInicial, double capacidadCombustible) throws AstreaException {
        if (combustibleInicial <= 0 || capacidadCombustible <= 0) {
            throw new AstreaException("El combustible inicial y la capacidad deben ser mayores a 0");
        }
        if (combustibleInicial > capacidadCombustible) {
            throw new AstreaException("El combustible inicial excede la capacidad de la nave");
        }
        this.matricula = matricula;
        this.modelo = modelo;
        this.combustible = combustibleInicial;
        this.capacidadCombustible = capacidadCombustible;
    }
    public void repostarCombustible(double cantidad) throws AstreaException {
        if (cantidad <= 0) {
            throw new AstreaException("La cantidad para recargar debe ser mayor a 0");
        }
        if (this.combustible + cantidad > this.capacidadCombustible) {
            throw new AstreaException("La recarga excede la capacidad máxima");
        }
        this.combustible += cantidad;
    }
    public String getMatricula() { return matricula; }
    public String getModelo() { return modelo; }
    public double getCombustible() { return combustible; }
    public double getCapacidadCombustible() { return capacidadCombustible; }

    public abstract void viajar(double distanciaAñosLuz) throws CombustibleInsuficienteException, AstreaException;
}