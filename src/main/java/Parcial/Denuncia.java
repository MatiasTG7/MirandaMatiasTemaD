package Parcial;

public class Denuncia {
    private int codD;
    private String prioridad;
    private OrdenComposicion ordenAsignada;

    public Denuncia(int codD, String prioridad) {
        this.codD = codD;
        this.prioridad = prioridad;
    }

    public void setOrdenAsignada(OrdenComposicion orden) { this.ordenAsignada = orden; }
    public OrdenComposicion getOrdenAsignada() { return ordenAsignada; }

    public boolean esPrioridadValida() {
        return "Alta".equals(prioridad) || "Media".equals(prioridad) || "Baja".equals(prioridad);
    }
}