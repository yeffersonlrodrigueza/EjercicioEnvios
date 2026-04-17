package co.edu.uniquindio.model;

public class EnvioInternacional extends Envio {

    private final double COSTO_ARANCEL = 10000;

    public EnvioInternacional (int codigo, double peso, CiudadDestino ciudadDestino){
        super(codigo,peso,ciudadDestino);
    }

    @Override
    public double calcularCostoEnvio() {

        double resultado = getCiudadDestino().costo() * getPeso() + COSTO_ARANCEL;
        return resultado;
    }
}
