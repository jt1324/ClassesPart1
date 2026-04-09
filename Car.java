public class Car {
    private String brand = "Volvo";
    private String model = "V40";
    private int year = 2015;
    private int doors = 5;
    private String color = "Silver";
    private boolean convertible = false;

    public String getMake() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getDoors() {
        return doors;
    }

    public String getColor() {
        return color;
    }

    public boolean isConvertible() {
        return convertible;
    }

    public void describeCar() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Doors: " + doors);
        System.out.println("Color: " + color);
        System.out.println("Convertible: " + convertible);
    }
}
