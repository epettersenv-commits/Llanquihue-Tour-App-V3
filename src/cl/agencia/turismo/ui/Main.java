package cl.agencia.turismo.ui;

import cl.agencia.turismo.data.GestorServicios;
import cl.agencia.turismo.model.ServicioTuristico;

public class Main {
    public static void main(String[] args) {
        System.out.println("::::::: Llanquihue Tour - Servicios turísticos :::::::\n");

        try {
            GestorServicios gestor = new GestorServicios();
            ServicioTuristico[] servicios = gestor.crearServiciosDePrueba();

            for (ServicioTuristico servicio : servicios) {
                System.out.println(servicio + "\n");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear los servicios: " + e.getMessage());
        }
    }
}
