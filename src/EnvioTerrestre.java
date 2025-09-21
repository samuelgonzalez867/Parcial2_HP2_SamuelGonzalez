// EnvioTerrestre.java
public class EnvioTerrestre extends Envio {
    private static final double TARIFA_POR_KM = 1500;
    private static final double RECARGO_POR_KG = 2000;

    public EnvioTerrestre(String codigo, String cliente, double pesoKg, double distanciaKm) {
        super(codigo, cliente, pesoKg, distanciaKm);
    }

    @Override
    public double calcularTarifa() {
        return TARIFA_POR_KM * distanciaKm + RECARGO_POR_KG * pesoKg;
    }

    @Override
    public String getTipo() {
        return "Terrestre";
    }
}

