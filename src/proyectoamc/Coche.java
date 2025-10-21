package proyectoamc;

public class Coche {
    // 5 atributos
    private String marca;
    private String modelo;
    private int año;
    private double precio;
    private String color;
    
    // Constructor
    public Coche(String marca, String modelo, int año, double precio, String color) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.precio = precio;
        this.color = color;
    }
    
    // Getters & Setters
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public int getAño() {
        return año;
    }
    
    public void setAño(int año) {
        this.año = año;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    // 5 métodos diferentes a Getters & Setters
    public void acelerar() {
        System.out.println("El coche " + marca + " " + modelo + " está acelerando");
    }
    
    public void frenar() {
        System.out.println("El coche " + marca + " " + modelo + " está frenando");
    }
    
    public void mostrarInfo() {
        System.out.println("Coche: " + marca + " " + modelo + " - Año: " + año);
    }
    
    public double calcularDepreciacion(int añoActual) {
        int añosAntiguedad = añoActual - año;
        return precio * (0.9 * añosAntiguedad);
    }
    
    public void cambiarColor(String nuevoColor) {
        System.out.println("Cambiando color de " + color + " a " + nuevoColor);
        this.color = nuevoColor;
    }
}