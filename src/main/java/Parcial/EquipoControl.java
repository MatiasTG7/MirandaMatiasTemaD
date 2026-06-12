package Parcial;
import java.util.ArrayList;
import java.util.List;

public class EquipoControl {
    private String codigo;
    private String estado;
    private List<Miembro> miembros = new ArrayList<>();

    public EquipoControl(String codigo, String estado) {
        this.codigo = codigo;
        this.estado = estado;
    }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public List<Miembro> getMiembros() { return miembros; }
    public void addMiembro(Miembro m) { this.miembros.add(m); }
}