package Parcial;

public class cuenta {
    private int nroCuenta;
    private double saldo;

   
    public cuenta(int nroCuenta, double saldo) {
        this.nroCuenta = nroCuenta;
        this.saldo = saldo;
    }

    
    public cuenta() {
    }

    public double retirarDinero(double monto) throws Exception {
        if (monto > saldo) {
            throw new Exception("No hay saldo suficiente.");
        } else {
            this.saldo -= monto;
            return saldo;
        }
    }

    public void depositarDinero(cuenta c, double monto) {
        c.saldo += monto;
    }

    public void transferirDinero(cuenta c2, double monto) throws Exception {
        this.retirarDinero(monto);
        c2.depositarDinero(c2, monto);
    }

    public boolean CuentasDiferentes(cuenta c2) {
        return !this.equals(c2); 
    }

    public void OperacionTildada(int mili) {
        try {
            Thread.sleep(mili);
            System.out.println("El tiempo de operacion es coherente");
        } catch (InterruptedException e) {
            System.out.println("Tiempo de espera excedido...!! " + mili + " milisegundos");
        }
    }
}