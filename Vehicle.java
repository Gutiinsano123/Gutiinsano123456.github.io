package modelo;

public class Vehicle {
    private String plate;    // número de placa (único)
    private String brand;
    private String model;
    private int year;        // año de fabricación

    public Vehicle(String plate, String brand, String model, int year) {
        this.plate = plate;
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public String getPlate() { return plate; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }

    public void setPlate(String plate) { this.plate = plate; }
    public void setBrand(String brand) { this.brand = brand; }
    public void setModel(String model) { this.model = model; }
    public void setYear(int year) { this.year = year; }

    @Override
    public String toString() {
        return "Plate: " + plate + ", Brand: " + brand + ", Model: " + model + ", Year: " + year;
    }
}
