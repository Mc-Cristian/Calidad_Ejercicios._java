package Comportamiento;

interface Estado {
    void manejar();
}

// Estados concretos
class EstadoEncendido implements Estado {
    public void manejar() {
        System.out.println("La máquina está encendida");
    }
}

class EstadoApagado implements Estado {
    public void manejar() {
        System.out.println("La máquina está apagada");
    }
}

// Contexto
class Maquina {
    private Estado estado;
    public void setEstado(Estado e) { this.estado = e; }
    public void accion() { estado.manejar(); }
}

// Clase de prueba
public class State {
    public static void main(String[] args) {
        Maquina maquina = new Maquina();

        Estado encendido = new EstadoEncendido();
        Estado apagado = new EstadoApagado();

        maquina.setEstado(encendido);
        maquina.accion();

        maquina.setEstado(apagado);
        maquina.accion();
    }
}
