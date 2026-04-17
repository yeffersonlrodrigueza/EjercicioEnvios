package co.edu.uniquindio.model;

public abstract class Envio {

    //Atributos
    private int codigo;
    private double peso;
    private CiudadDestino ciudadDestino;

    public Envio(int codigo, double peso, CiudadDestino ciudadDestino){
        this.codigo = codigo;
        this.peso = peso;
        this.ciudadDestino = ciudadDestino;
    }

    public abstract double calcularCostoEnvio();

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public CiudadDestino getCiudadDestino() {
        return ciudadDestino;
    }

    public void setCiudadDestino(CiudadDestino ciudadDestino) {
        this.ciudadDestino = ciudadDestino;
    }
}
