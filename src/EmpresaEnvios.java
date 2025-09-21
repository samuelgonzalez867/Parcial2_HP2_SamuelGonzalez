// EmpresaEnvios.java
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmpresaEnvios {
    private List<Envio> envios;

    public EmpresaEnvios() {
        envios = new ArrayList<>();
    }

    public void agregarEnvio(Envio e) {
        envios.add(e);
    }

    public boolean retirarEnvioPorCodigo(String codigo) {
        Optional<Envio> encontrado = envios.stream()
                .filter(e -> e.getCodigo().equalsIgnoreCase(codigo))
                .findFirst();
        if (encontrado.isPresent()) {
            envios.remove(encontrado.get());
            return true;
        }
        return false;
    }

    public List<Envio> listarEnvios() {
        return new ArrayList<>(envios);
    }

    public Envio buscarPorCodigo(String codigo) {
        return envios.stream().filter(e -> e.getCodigo().equalsIgnoreCase(codigo)).findFirst().orElse(null);
    }
}
