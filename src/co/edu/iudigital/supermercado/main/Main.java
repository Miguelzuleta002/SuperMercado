package co.edu.iudigital.supermercado.main;

import co.edu.iudigital.supermercado.hilo.Cajera;
import co.edu.iudigital.supermercado.modelo.ClienteProducto;
import co.edu.iudigital.supermercado.modelo.Producto;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal para probar la simulación de cobro concurrente.
 */
public class Main {
    public static void main(String[] args) {
        // Creación de productos con su nombre, precio y tiempo de procesamiento en milisegundos
        Producto manzana = new Producto("Manzana", 1.5, 1000);   // 1 segundo
        Producto pan = new Producto("Pan", 2.0, 1500);           // 1.5 segundos
        Producto leche = new Producto("Leche", 3.0, 2000);       // 2 segundos
        Producto cereal = new Producto("Cereal", 4.5, 2500);     // 2.5 segundos
        Producto carne = new Producto("Carne", 10.0, 3000);      // 3 segundos

        // Productos para el Cliente 1
        List<Producto> productosCliente1 = new ArrayList<>();
        productosCliente1.add(manzana);
        productosCliente1.add(pan);
        productosCliente1.add(leche);

        // Productos para el Cliente 2
        List<Producto> productosCliente2 = new ArrayList<>();
        productosCliente2.add(cereal);
        productosCliente2.add(carne);
        productosCliente2.add(manzana);

        // Creación de Clientes
        ClienteProducto cliente1 = new ClienteProducto("Juan Pérez", productosCliente1);
        ClienteProducto cliente2 = new ClienteProducto("María Gómez", productosCliente2);

        // Tiempo inicial de referencia
        long initialTime = System.currentTimeMillis();

        // Creación de Cajeras (Runnables)
        Cajera cajera1 = new Cajera("Ana", cliente1, initialTime);
        Cajera cajera2 = new Cajera("Luisa", cliente2, initialTime);

        // Creación e inicio de hilos
        Thread hiloCajera1 = new Thread(cajera1);
        Thread hiloCajera2 = new Thread(cajera2);

        System.out.println("=== INICIANDO SIMULACIÓN DE COBRO EN SUPERMERCADO ===");
        hiloCajera1.start();
        hiloCajera2.start();
    }
}
