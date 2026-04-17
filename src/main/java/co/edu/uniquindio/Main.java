package co.edu.uniquindio;

import co.edu.uniquindio.model.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main() {

        CiudadDestino cd1 = new CiudadDestino("Armenia", 630001, 2500);

        Envio envio1 = new EnvioInternacional(11, 25, cd1);
        System.out.println("el costo total es:" + envio1.calcularCostoEnvio());


        Envio envio2 = new EnvioInternacional(145,10,cd1);
        System.out.println("el costo total es:" + envio2.calcularCostoEnvio());


        Envio envio3 = new EnvioUrgente(111, 5, cd1);
        System.out.println("el costo total de urgencia es:" + envio3.calcularCostoEnvio());

    }

}
