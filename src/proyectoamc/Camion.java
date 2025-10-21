package proyectoamc;

public class Camion {
    // 5 atributos
    private String marca;
    private double capacidadCarga;
    private int ejes;
    private boolean refrigerado;
    private String tipoCombustible;
    
    // Constructor
    public Camion(String marca, double capacidadCarga, int ejes, boolean refrigerado, String tipoCombustible) {
        this.marca = marca;
        this.capacidadCarga = capacidadCarga;
        this.ejes = ejes;
        this.refrigerado = refrigerado;
        this.tipoCombustible = tipoCombustible;
    }
    
    // Getters & Setters
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public double getCapacidadCarga() {
        return capacidadCarga;
    }
    
    public void setCapacidadCarga(double capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }
    
    public int getEjes() {
        return ejes;
    }
    
    public void setEjes(int ejes) {
        this.ejes = ejes;
    }
    
    public boolean isRefrigerado() {
        return refrigerado;
    }
    
    public void setRefrigerado(boolean refrigerado) {
        this.refrigerado = refrigerado;
    }
    
    public String getTipoCombustible() {
        return tipoCombustible;
    }
    
    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }
    
    // 5 métodos diferentes a Getters & Setters
    public void cargarMercancia(double peso) {
        if (peso <= capacidadCarga) {
            System.out.println("Cargando " + peso + " toneladas en el camión " + marca);
        } else {
            System.out.println("¡Excede la capacidad máxima de carga!");
        }
    }
    
    public void descargar() {
        System.out.println("Descargando mercancía del camión " + marca);
    }
    
    public void revisarPresionNeumaticos() {
        System.out.println("Revisando presión de los " + ejes * 2 + " neumáticos");
    }
    
    public boolean puedeTransportarAlimentos() {
        return refrigerado;
    }
    
    public double calcularConsumoCombustible(double distancia) {
        double consumoBase = distancia * 0.3; // 0.3 litros por km
        if (tipoCombustible.equals("Diesel")) {
            consumoBase *= 0.8;
        }
        return consumoBase;
    }
}