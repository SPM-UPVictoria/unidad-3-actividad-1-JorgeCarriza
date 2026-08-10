package com.astrea.core;

public class NaveExploracion extends NaveEspacial implements Propulsable, Defendible{
    private double nivelEscudo;
    public NaveExploracion (String matricula, String modelo, double combustibleInicial, double capacidadCombustible, double nivelEscudo) throws AstreaException{
        super(matricula, modelo, combustibleInicial, capacidadCombustible);

        if (nivelEscudo <0 || nivelEscudo > 100){
            throw new AstreaException("el nivel del escudo debe de estar entre 10 y 100");
        }

        this.nivelEscudo=nivelEscudo;

    }
    public double getNivelEscudo() {
        return nivelEscudo;
    }

    @Override
    public void viajar (double distanciaAñosLuz) throws CombustibleInsuficienteException, AstreaException{
        if ( distanciaAñosLuz <= 0){
            throw new AstreaException("La distancia debe ser mayor a cero");
        }
        double combustibleNecesario = distanciaAñosLuz * 1.0;
        if (this.combustible < combustibleNecesario){
            throw new CombustibleInsuficienteException("Combustible insuficiente para el viaje");
        }
        this.combustible-= combustibleNecesario;
    }

    @Override
    public void activarHiperviaje(double factorWarp) throws FallaSistemasException, CombustibleInsuficienteException{
        if (factorWarp > 5.0){
            throw new FallaSistemasException("Error: El factor Warp supera el límite seguro de 5.0");
        }
        double combustibleNecesario = factorWarp*10.0;

        if(this.combustible < combustibleNecesario){
            throw new CombustibleInsuficienteException("Combustible insuficiente para usar el hiperviaje");
        }
        this.combustible -= combustibleNecesario;
    }
    @Override
    public void recibirImpacto(double potenciaDano) throws EscudoCriticoException {
        this.nivelEscudo -= potenciaDano;
        if (this.nivelEscudo <= 0) {
            this.nivelEscudo = 0;
            throw new EscudoCriticoException("Alerta: Los escudos de la nave han colapsado");
        }
    }
}
