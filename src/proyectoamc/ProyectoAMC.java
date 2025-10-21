package proyectoamc;

public class ProyectoAMC {

    public static void main(String[] args) {
        // Crear 1 objeto de cada clase (3 objetos en total)
        Coche coche1 = new Coche("Toyota", "Corolla", 2022, 25000.0, "Rojo");
        Motocicleta moto1 = new Motocicleta("Honda", 600, "Deportiva", false, 1500);
        Camion camion1 = new Camion("Volvo", 15.5, 3, true, "Diesel");
        
        // Imprimir 1 atributo de cada objeto
        System.out.println("=== ATRIBUTOS DE LOS OBJETOS ===");
        System.out.println("Marca del coche: " + coche1.getMarca());
        System.out.println("Cilindrada de la moto: " + moto1.getCilindrada() + "cc");
        System.out.println("Capacidad de carga del camión: " + camion1.getCapacidadCarga() + " toneladas");
        
        // Demostración de algunos métodos
        System.out.println("\n=== DEMOSTRACIÓN DE MÉTODOS ===");
        coche1.acelerar();
        moto1.hacerCaballito();
        camion1.cargarMercancia(10.0);
    }
}