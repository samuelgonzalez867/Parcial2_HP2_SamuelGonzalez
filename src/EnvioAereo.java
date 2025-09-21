// EnvioAereo.java
public class EnvioAereo extends Envio {
    private static final double TARIFA_POR_KM = 5000;
    private static final double RECARGO_POR_KG = 4000;

    public EnvioAereo(String codigo, String cliente, double pesoKg, double distanciaKm) {
        super(codigo, cliente, pesoKg, distanciaKm);
    }

    @Override
    public double calcularTarifa() {
        return TARIFA_POR_KM * distanciaKm + RECARGO_POR_KG * pesoKg;
    }

    @Override
    public String getTipo() {
        return "Aéreo";
    }
}
