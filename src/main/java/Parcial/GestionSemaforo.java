package Parcial;

public class GestionSemaforo {

     public class OrdenYaAsignadaException extends RuntimeException {
    public OrdenYaAsignadaException(String mensaje) {
        super(mensaje);
    }
  }
   public void asignarOrden(Denuncia denuncia, OrdenComposicion orden) {
        if (denuncia.getOrdenAsignada() != null) {
            throw new OrdenYaAsignadaException("Orden ya asignada a esta denuncia");
        }
        denuncia.setOrdenAsignada(orden);
    }

    public void finalizarReparacion(OrdenComposicion orden, EquipoControl equipo) {
        equipo.setEstado("Libre");
        for (Miembro m : equipo.getMiembros()) {
            m.setLibre(true);
        }
    }

    public int calcularEstadisticas(Semaforo semaforo) {
        return semaforo.getHistoricoDenuncias().size();
    }
}