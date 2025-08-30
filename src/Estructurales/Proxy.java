package Estructurales;

interface Servicio {
    void operacion();
}

// Servicio real
class ServicioReal implements Servicio {
    public void operacion() {
        System.out.println("Operación realizada por ServicioReal");
    }
}

// Proxy
class ProxyServicio implements Servicio {
    private ServicioReal servicioReal;

    public void operacion() {
        if (servicioReal == null) {
            servicioReal = new ServicioReal();
        }
        System.out.println("Proxy: controlando el acceso al ServicioReal");
        servicioReal.operacion();
    }
}

// Clase de prueba
public class Proxy {
    public static void main(String[] args) {
        Servicio servicio = new ProxyServicio();
        servicio.operacion();
    }
}
