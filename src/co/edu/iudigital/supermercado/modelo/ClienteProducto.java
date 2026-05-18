package co.edu.iudigital.supermercado.modelo;

import java.util.List;

/**
 * Clase que representa a un cliente y los productos que lleva en su carro de compras.
 */
public class ClienteProducto {
    private String nombre;
    private List<Producto> carroCompras;

    public ClienteProducto(String nombre, List<Producto> carroCompras) {
        this.nombre = nombre;
        this.carroCompras = carroCompras;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Producto> getCarroCompras() {
        return carroCompras;
    }

    public void setCarroCompras(List<Producto> carroCompras) {
        this.carroCompras = carroCompras;
    }
}
