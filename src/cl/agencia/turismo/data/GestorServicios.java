package cl.agencia.turismo.data;

import cl.agencia.turismo.model.*;

/**
 * Crea instancias de prueba de los servicios turísticos de la agencia
 *
 * @author Elizabeth Pettersen
 */
public class GestorServicios {

    /**
     * Crea dos objetos de cada tipo de servicio turístico
     *
     * @return arreglo con los seis servicios de prueba
     */
    public ServicioTuristico[] crearServiciosDePrueba() {
        return new ServicioTuristico[]{
                new RutaGastronomica("Sabores del Lago", 4.5, 5),
                new RutaGastronomica("Ruta del Kuchen", 3, 3),
                new PaseoLacustre("Atardecer en el Lago Llanquihue", 2, "Catamarán"),
                new PaseoLacustre("Navegación al Volcán Osorno", 1.5, "Lancha"),
                new ExcursionCultural("Herencia Alemana", 5, "Museo Colonial Alemán de Frutillar"),
                new ExcursionCultural("Historia de Puerto Varas", 3.5, "Iglesia del Sagrado Corazón")
        };
    }
}
