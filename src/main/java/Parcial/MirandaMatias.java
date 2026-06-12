package Parcial;

public class MirandaMatias {

    /**
     * 3. Prueba de Robustez ante Duplicados
     * Si la denuncia ya posee una orden asignada, dispara inmediatamente la excepción.
     */
    public void asignarOrden(Denuncia denuncia, OrdenComposicion orden) {
        if (denuncia.getOrdenAsignada() != null) {
            throw new OrdenYaAsignada("Orden ya asignada a esta denuncia");
        }
        denuncia.setOrdenAsignada(orden);
    }

    /**
     * 4. Prueba de Flujo de Reparación Exitoso
     * El equipo pasa a "Libre" y cada uno de sus miembros cambia su estado libre a true.
     */
    public void finalizarReparacion(OrdenComposicion orden, EquipoControl equipo) {
        equipo.setEstado("Libre");
        for (Miembro m : equipo.getMiembros()) {
            m.setLibre(true);
        }
    }

    /**
     * 6. Prueba de Métricas Estadísticas e Historial
     * Calcula cuántas veces se ha hecho una denuncia a un semáforo específico.
     */
    public int calcularEstadisticas(Semaforo semaforo) {
        return semaforo.getHistoricoDenuncias().size();
    }
}