package co.edu.uniquindio.model;

public class EnvioUrgente extends Envio{

        private final double URGENTE = 15000;

    public EnvioUrgente (int codigo, double peso, CiudadDestino ciudadDestino){
        super(codigo, peso, ciudadDestino);
    }

    @Override
    public double calcularCostoEnvio() {

        double resultado = getCiudadDestino().costo() * getPeso() + URGENTE;
        return resultado;
    }

}
