// EnvioMaritimo.java
public class EnvioMaritimo extends Envio {
    private static final double TARIFA_POR_KM = 800;
    private static final double RECARGO_POR_KG = 1000;

    public EnvioMaritimo(String codigo, String cliente, double pesoKg, double distanciaKm) {
        super(codigo, cliente, pesoKg, distanciaKm);
    }

    @Override
    public double calcularTarifa() {
        return TARIFA_POR_KM * distanciaKm + RECARGO_POR_KG * pesoKg;
    }

    @Override
    public String getTipo() {
        return "Marítimo";
    }
}
