package Comportamiento;

interface Comando {
    void ejecutar();
}

// Comandos concretos
class ComandoEncender implements Comando {
    public void ejecutar() {
        System.out.println("Luz encendida");
    }
}

class ComandoApagar implements Comando {
    public void ejecutar() {
        System.out.println("Luz apagada");
    }
}

// Invocador
class ControlRemoto {
    private Comando comando;
    public void setComando(Comando c) { this.comando = c; }
    public void presionarBoton() { comando.ejecutar(); }
}

// Clase de prueba
public class Command {
    public static void main(String[] args) {
        ControlRemoto control = new ControlRemoto();
        Comando encender = new ComandoEncender();
        Comando apagar = new ComandoApagar();

        control.setComando(encender);
        control.presionarBoton();

        control.setComando(apagar);
        control.presionarBoton();
    }
}
