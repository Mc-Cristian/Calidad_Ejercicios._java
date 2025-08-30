package Estructurales;

import java.util.ArrayList;
import java.util.List;

// Componente
interface Componente {
    void mostrar();
}

// Hoja
class Hoja implements Componente {
    private String nombre;
    Hoja(String nombre) { this.nombre = nombre; }
    public void mostrar() {
        System.out.println("Hoja: " + nombre);
    }
}

// Compuesto
class Compuesto implements Componente {
    private String nombre;
    private List<Componente> hijos = new ArrayList<>();
    Compuesto(String nombre) { this.nombre = nombre; }
    public void agregar(Componente c) { hijos.add(c); }
    public void mostrar() {
        System.out.println("Compuesto: " + nombre);
        for (Componente c : hijos) c.mostrar();
    }
}

// Clase de prueba
public class Composite {
    public static void main(String[] args) {
        Compuesto root = new Compuesto("Raíz");
        root.agregar(new Hoja("Hoja1"));
        root.agregar(new Hoja("Hoja2"));

        Compuesto sub = new Compuesto("SubCompuesto");
        sub.agregar(new Hoja("Hoja3"));
        root.agregar(sub);

        root.mostrar();
    }
}
