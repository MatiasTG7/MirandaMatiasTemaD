package Parcial;

public class Miembro {
    private int id;
    private String nombre;
    private boolean libre;

    public Miembro(int id, String nombre, boolean libre) {
        this.id = id;
        this.nombre = nombre;
        this.libre = libre;
    }

    public boolean isLibre() { return libre; }
    public void setLibre(boolean libre) { this.libre = libre; }
}