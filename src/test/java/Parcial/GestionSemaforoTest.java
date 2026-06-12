package Parcial;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;

public class GestionSemaforoTest {

    private MirandaMatias service; 
    private Semaforo semaforoDefecto;

    @BeforeEach
    public void setup() {
        service = new MirandaMatias(); 
        semaforoDefecto = new Semaforo(101);
    }

    @AfterEach
    public void teardown() {
        System.out.println("Prueba individual finalizada correctamente.");
    }

    @Test
    public void testComposicionSemaforoYLuces() {
        assertEquals(3, semaforoDefecto.getLuces().size());
        Luz luzPosicionCero = semaforoDefecto.getLuces().get(0);
        Luz mismaLuzInterna = semaforoDefecto.getLuces().get(0);
        assertSame(luzPosicionCero, mismaLuzInterna);
    }

    @Test
    @Timeout(value = 400, unit = TimeUnit.MILLISECONDS)
    public void testAsignarOrdenDuplicadaLanzaExcepcion() {
        Denuncia denunciaConOrden = new Denuncia(5001, "Media");
        OrdenComposicion ordenInicial = new OrdenComposicion(1);
        denunciaConOrden.setOrdenAsignada(ordenInicial);
        OrdenComposicion segundaOrden = new OrdenComposicion(2);

        assertThrows(OrdenYaAsignada.class, () -> {
            service.asignarOrden(denunciaConOrden, segundaOrden);
        });
    }

    @Test
    public void testFlujoReparacionExitoso() {
        OrdenComposicion orden = new OrdenComposicion(99);
        EquipoControl equipo = new EquipoControl("EQ-01", "Ocupado");

        equipo.addMiembro(new Miembro(1, "Juan", false));
        equipo.addMiembro(new Miembro(2, "Pedro", false));
        equipo.addMiembro(new Miembro(3, "Marta", false));
        equipo.addMiembro(new Miembro(4, "Lucia", false));

        service.finalizarReparacion(orden, equipo);

        assertEquals("Libre", equipo.getEstado());
        for (Miembro miembro : equipo.getMiembros()) {
            assertTrue(miembro.isLibre());
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"Alta", "Media", "Baja"})
    public void testPrioridadesValidas(String prioridad) {
        Denuncia denuncia = new Denuncia(700, prioridad);
        assertTrue(denuncia.esPrioridadValida());
    }

    @Test
    public void testMetricasEstadisticasHistorial() {
        Denuncia d1 = new Denuncia(301, "Baja");
        Denuncia d2 = new Denuncia(302, "Media");
        Denuncia d3 = new Denuncia(303, "Alta");

        semaforoDefecto.agregarDenunciaAlHistorial(d1);
        semaforoDefecto.agregarDenunciaAlHistorial(d2);
        semaforoDefecto.agregarDenunciaAlHistorial(d3);

        int totalDenuncias = service.calcularEstadisticas(semaforoDefecto);
        assertEquals(3, totalDenuncias);
    }
}