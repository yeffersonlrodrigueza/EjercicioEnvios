package co.edu.uniquindio.model;

import java.util.ArrayList;
import java.util.List;

public class EmpresaEnvio {

    //Atributos
    private String nombre;
    private int nit;
    private String direccion;

    //Relaciones
    private List<Cliente> listClientes;
    private List<Envio> listEnvios;


    public EmpresaEnvio(String nombre, int nit, String direccion){
        this.nombre = nombre;
        this.nit = nit;
        this.direccion = direccion;
        this.listClientes = new ArrayList<>();
        this.listEnvios = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNit() {
        return nit;
    }

    public void setNit(int nit) {
        this.nit = nit;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<Cliente> getListClientes() {
        return listClientes;
    }

    public void setListClientes(List<Cliente> listClientes) {
        this.listClientes = listClientes;
    }

    public List<Envio> getListEnvios() {
        return listEnvios;
    }

    public void setListEnvios(List<Envio> listEnvios) {
        this.listEnvios = listEnvios;
    }
}
