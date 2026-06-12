package Parcial;
import java.util.ArrayList;
import java.util.List;

public class Semaforo {
    private int nro;
    private List<Luz> luces = new ArrayList<>();
    private List<Denuncia> historicoDenuncias = new ArrayList<>();

    public Semaforo(int nro) {
        this.nro = nro;
        this.luces.add(new Luz("L1-" + nro, "Rojo"));
        this.luces.add(new Luz("L2-" + nro, "Amarillo"));
        this.luces.add(new Luz("L3-" + nro, "Verde"));
    }

    public List<Luz> getLuces() { return luces; }
    public List<Denuncia> getHistoricoDenuncias() { return historicoDenuncias; }
    public void agregarDenunciaAlHistorial(Denuncia d) { this.historicoDenuncias.add(d); }
}