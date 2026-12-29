package casa3;

public class Main {
    public static void main(String[] args) {
        Servicio s = new Servicio();
        s.setNombre("API Auth");
        s.setPuerto(8080);
        s.setCantidadPeticiones(0);

        s.setPuerto(-1);
        s.registrarPeticion();

        s.iniciar();
        s.registrarPeticion();
        s.registrarPeticion();

        System.out.println(s.getNombre() + " :" + s.getPuerto() + " | Activo: " + s.isActivo() + " | Peticiones: " + s.getCantidadPeticiones());

        s.detener();
        System.out.println("Estado final activo: " + s.isActivo());
    }
}
