package proyectoamc;

public class Motocicleta {
    // 5 atributos
    private String marca;
    private int cilindrada;
    private String tipo;
    private boolean tieneMaletero;
    private int kilometraje;
    
    // Constructor
    public Motocicleta(String marca, int cilindrada, String tipo, boolean tieneMaletero, int kilometraje) {
        this.marca = marca;
        this.cilindrada = cilindrada;
        this.tipo = tipo;
        this.tieneMaletero = tieneMaletero;
        this.kilometraje = kilometraje;
    }
    
    // Getters & Setters
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public int getCilindrada() {
        return cilindrada;
    }
    
    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public boolean isTieneMaletero() {
        return tieneMaletero;
    }
    
    public void setTieneMaletero(boolean tieneMaletero) {
        this.tieneMaletero = tieneMaletero;
    }
    
    public int getKilometraje() {
        return kilometraje;
    }
    
    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }
    
    // 5 métodos diferentes a Getters & Setters
    public void hacerCaballito() {
        System.out.println("La motocicleta " + marca + " está haciendo un caballito");
    }
    
    public void revisarNeumaticos() {
        System.out.println("Revisando neumáticos de la motocicleta " + marca);
    }
    
    public boolean necesitaMantenimiento() {
        return kilometraje > 5000;
    }
    
    public void mostrarEspecificaciones() {
        System.out.println("Moto " + marca + " - " + cilindrada + "cc - Tipo: " + tipo);
    }
    
    public void transportarPasajero() {
        System.out.println("Transportando pasajero en la motocicleta " + marca);
    }
}