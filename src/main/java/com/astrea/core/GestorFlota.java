package com.astrea.core;
import java.util.ArrayList;
import java.util.List;

public class GestorFlota {
    private List<NaveEspacial> naves;
    public GestorFlota() {
        this.naves = new ArrayList<>();
    }
    public void agregarNave(NaveEspacial nave) throws AstreaException {
        if (nave == null) {
            throw new AstreaException("No se puede agregar una nave nula.");
        }
        for (NaveEspacial n : naves) {
            if (n.getMatricula().equalsIgnoreCase(nave.getMatricula())) {
                throw new AstreaException("Ya existe una nave registrada con la matrícula: " + nave.getMatricula());
            }
        }
        naves.add(nave);
    }
    public NaveEspacial buscarNave(String matricula) throws AstreaException {
        for (NaveEspacial n : naves) {
            if (n.getMatricula().equalsIgnoreCase(matricula)) {
                return n;
            }
        }
        throw new AstreaException("No se encontro la nave con la matricula: " + matricula);
    }
    public void ejecutarMision(String matricula, double distancia) throws AstreaException, CombustibleInsuficienteException {
        NaveEspacial nave = buscarNave(matricula);
        nave.viajar(distancia);
    }
    public double calcularCombustibleTotal() {
        double total = 0;
        for (NaveEspacial n : naves) {
            total += n.getCombustible();
        }
        return total;
    }
    public List<NaveEspacial> getNaves() {
        return naves;
    }
}