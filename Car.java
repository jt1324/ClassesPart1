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

    public void setMake(String brand) {
        if (brand == null) brand = "Unknown";
        String lowerCaseBrand = brand.toLowerCase();
        switch (lowerCaseBrand) {
            case "volvo", "porsche", "mercedes" -> this.brand = brand;
            default -> {
                this.brand = "Unsupported";
            }
        }
        
    }

    public void setModel(String model) {
        this.model = model;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public void setDoors(int doors) {
        this.doors = doors;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public void setConvertible(boolean convertible) {
        this.convertible = convertible;
    }

    public void describeCar() {
        System.out.print("Brand: " + brand);
        System.out.print(" Model: " + model);
        System.out.print(" Year: " + year);
        System.out.print(" Doors: " + doors);
        System.out.print(" Color: " + color);
        System.out.print(" Convertible: " + convertible);
        System.out.println();
    }
}
