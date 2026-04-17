package co.edu.uniquindio.model;

public class EnvioNacional extends Envio {

    public EnvioNacional(int codigo, double peso, CiudadDestino ciudadDestino){
        super(codigo, peso, ciudadDestino);
    }

    @Override
    public double calcularCostoEnvio() {
        double resultado = getCiudadDestino().costo() * getPeso();
        return resultado;
    }
}
