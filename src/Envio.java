// Envio.java
public abstract class Envio {
    protected String codigo;
    protected String cliente;
    protected double pesoKg;
    protected double distanciaKm;

    public Envio(String codigo, String cliente, double pesoKg, double distanciaKm) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.pesoKg = pesoKg;
        this.distanciaKm = distanciaKm;
    }

    public String getCodigo() { return codigo; }
    public String getCliente() { return cliente; }
    public double getPesoKg() { return pesoKg; }
    public double getDistanciaKm() { return distanciaKm; }

    public abstract double calcularTarifa();

    public abstract String getTipo();

    @Override
    public String toString() {
        return String.format("%s - %s - %.2fkg - %.2fkm - %s", codigo, cliente, pesoKg, distanciaKm, formatMoney(calcularTarifa()));
    }

    protected String formatMoney(double valor){
        return String.format("$%.0f", valor);
    }
}

