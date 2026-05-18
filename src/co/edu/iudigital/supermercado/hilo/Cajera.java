package co.edu.iudigital.supermercado.hilo;

import co.edu.iudigital.supermercado.modelo.ClienteProducto;
import co.edu.iudigital.supermercado.modelo.Producto;

/**
 * Clase Cajera que implementa Runnable para procesar el cobro en un hilo independiente.
 */
public class Cajera implements Runnable {
    private String nombre;
    private ClienteProducto cliente;
    private long initialTime;

    public Cajera(String nombre, ClienteProducto cliente, long initialTime) {
        this.nombre = nombre;
        this.cliente = cliente;
        this.initialTime = initialTime;
    }

    @Override
    public void run() {
        System.out.println("La cajera " + this.nombre + " COMIENZA A PROCESAR LA COMPRA DEL CLIENTE " 
                + this.cliente.getNombre() + " EN EL TIEMPO: " 
                + (System.currentTimeMillis() - this.initialTime) / 1000.0 + " seg");

        double costoTotal = 0;
        int contProducto = 1;

        for (Producto producto : cliente.getCarroCompras()) {
            this.esperarXSegundos(producto.getTiempoProcesamiento());
            System.out.println("Procesado el producto " + contProducto 
                    + " (" + producto.getNombre() + ") -> Precio: $" + producto.getPrecio() 
                    + " -> Cliente: " + this.cliente.getNombre() 
                    + " -> Tiempo: " + (System.currentTimeMillis() - this.initialTime) / 1000.0 + " seg");
            costoTotal += producto.getPrecio();
            contProducto++;
        }

        System.out.println("La cajera " + this.nombre + " HA TERMINADO DE PROCESAR " 
                + this.cliente.getNombre() + " EN EL TIEMPO: " 
                + (System.currentTimeMillis() - this.initialTime) / 1000.0 + " seg"
                + " -> COSTO TOTAL: $" + costoTotal);
    }

    private void esperarXSegundos(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            System.err.println("Hilo interrumpido: " + ex.getMessage());
        }
    }
}
