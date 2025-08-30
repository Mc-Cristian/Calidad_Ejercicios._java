package Creacionales;

public class Singleton {
    private static Singleton instance;

    private Singleton() {
        // Constructor privado
    }

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("Ejemplo de patrón Singleton");
    }

    public static void main(String[] args) {
        Singleton obj = Singleton.getInstance();
        obj.showMessage();
    }
}
