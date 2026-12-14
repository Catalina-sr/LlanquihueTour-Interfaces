package cl.duoc.llanquihuetour.model;

public class Vehiculo implements Registrable{

    private String patente;
    private String marca;
    private String modelo;
    private int capacidad;

    public Vehiculo(String patente, String marca, String modelo, int capacidad){

        setPatente(patente);
        setMarca(marca);
        setModelo(modelo);
        setCapacidad(capacidad);
    }

    public String getPatente(){
        return patente;
    }

    public void setPatente(String patente){
        if (patente == null || patente.trim().isEmpty()){
            throw new IllegalArgumentException("La patente no puede estar vacía.");
        }
        this.patente = patente;
    }

    public String getMarca(){
        return marca;
    }

    public void setMarca(String marca){
        if (marca == null || marca.trim().isEmpty()){
            throw new IllegalArgumentException("La marca no puede estar vacía.");
        }
        this.marca = marca;
    }

    public String getModelo(){
        return modelo;
    }

    public void setModelo(String modelo){
        if (modelo == null || modelo.trim().isEmpty()){
            throw new IllegalArgumentException("El modelo no puede estar vacío.");
        }
        this.modelo = modelo;
    }

    public int getCapacidad(){
        return capacidad;
    }

    public void setCapacidad(int capacidad){
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a cero.");
        }
        this.capacidad = capacidad;
    }

    @Override
    public void mostrarResumen(){
        System.out.println(
                    "\nMarca: " + marca +
                    "\nModelo: " + modelo +
                    "\nPatente: " + patente +
                    "\nCapacidad: " + capacidad + " pasajeros");
    }

    @Override
    public String toString() {
        return
                "\nPatente: " + patente +
                "\nMarca: " + marca +
                "\nModelo: " + modelo +
                "\nCapacidad: " + capacidad;}
    }



