package Creacionales;

interface Producto {
    void mostrarTipo();
}

// Productos concretos
class ProductoA implements Producto {
    public void mostrarTipo() {
        System.out.println("Producto A creado");
    }
}

class ProductoB implements Producto {
    public void mostrarTipo() {
        System.out.println("Producto B creado");
    }
}

// Creador
abstract class Creador {
    abstract Producto crearProducto(String tipo);
}

// Creador concreto
class CreadorConcreto extends Creador {
    Producto crearProducto(String tipo) {
        if (tipo.equalsIgnoreCase("A")) return new ProductoA();
        if (tipo.equalsIgnoreCase("B")) return new ProductoB();
        return null;
    }
}

// Clase de prueba
public class FactoryMethod {
    public static void main(String[] args) {
        Creador creador = new CreadorConcreto();
        Producto p1 = creador.crearProducto("A");
        Producto p2 = creador.crearProducto("B");

        p1.mostrarTipo();
        p2.mostrarTipo();
    }
}
