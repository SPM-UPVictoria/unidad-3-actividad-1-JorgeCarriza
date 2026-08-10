package com.astrea.core;

import org.junit.Test;
import static org.junit.Assert.*;

public class NaveTest {

    // caminos felices

    @Test
    public void test01_creacionCorrectaNaveCarga() throws AstreaException {
        NaveCarga nave = new NaveCarga("CAR-001", "EVA-01", 100.0, 100.0, 20.0, 100.0);
        assertEquals("CAR-001", nave.getMatricula());
        assertEquals(100.0, nave.getCombustible(), 0.001);
    }

    @Test
    public void test02_creacionCorrectaNaveExploracion() throws AstreaException {
        NaveExploracion nave = new NaveExploracion("EXP-001", "EVA-02", 80.0, 100.0, 100.0);
        assertEquals("EXP-001", nave.getMatricula());
        assertEquals(100.0, nave.getNivelEscudo(), 0.001);
    }

    @Test
    public void test03_repostarCombustibleValido() throws AstreaException {
        NaveCarga nave = new NaveCarga("CAR-002", "EVA-03", 50.0, 100.0, 10.0, 50.0);
        nave.repostarCombustible(30.0);
        assertEquals(80.0, nave.getCombustible(), 0.001);
    }

    @Test
    public void test04_consumoLinealNaveExploracion() throws AstreaException, CombustibleInsuficienteException {
        NaveExploracion nave = new NaveExploracion("EXP-002", "Wall-e", 100.0, 100.0, 50.0);
        nave.viajar(20.0);
        assertEquals(80.0, nave.getCombustible(), 0.001);
    }

    // caso limite

    @Test
    public void test05_consumoExtraPorSobrecargaPeso() throws AstreaException, CombustibleInsuficienteException {
        NaveCarga nave = new NaveCarga("CAR-003", "EVA-05", 100.0, 100.0, 80.0, 100.0);
        nave.viajar(10.0);
        assertEquals(70.0, nave.getCombustible(), 0.001);
    }

    @Test(expected = FallaSistemasException.class)
    public void test06_saltoWarpExtremoSuperaLmite() throws AstreaException {
        NaveExploracion nave = new NaveExploracion("EXP-003", "Halcon Milenario", 100.0, 100.0, 100.0);
        nave.activarHiperviaje(6.0);
    }

    @Test
    public void test07_recibirImpactoDefensaLimiteEscudo() throws AstreaException, EscudoCriticoException {
        NaveExploracion nave = new NaveExploracion("EXP-004", "Ultrasonicos", 100.0, 100.0, 50.0);
        nave.recibirImpacto(30.0);
        assertEquals(20.0, nave.getNivelEscudo(), 0.001);
    }

    // flujos de error

    @Test(expected = CombustibleInsuficienteException.class)
    public void test08_viajeSinCombustibleSuficienteLanzaExcepcion() throws AstreaException, CombustibleInsuficienteException {
        NaveCarga nave = new NaveCarga("CAR-004", "T-Rex", 20.0, 100.0, 10.0, 100.0);
        nave.viajar(50.0);
    }

    @Test
    public void test09_verificacionAtomicidadCombustibleTrasFalla() throws AstreaException {
        NaveCarga nave = new NaveCarga("CAR-005", "Hercules", 20.0, 100.0, 10.0, 100.0);
        try {
            nave.viajar(50.0);
            fail("Debio lanzar CombustibleInsuficienteException");
        } catch (CombustibleInsuficienteException e) {
            assertEquals(20.0, nave.getCombustible(), 0.001);
        }
    }

    @Test(expected = AstreaException.class)
    public void test10_repostarExcedeCapacidadMaximaCombustible() throws AstreaException {
        NaveCarga nave = new NaveCarga("CAR-006", "EVA-06", 80.0, 100.0, 10.0, 50.0);
        nave.repostarCombustible(30.0);
    }
}
