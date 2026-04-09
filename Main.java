public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.setMake("Porsche");
        car.setModel("911");
        car.setYear(2020);
        car.setDoors(2);
        car.setColor("Black");
        car.setConvertible(true);
        System.out.println("Make: " + car.getMake());
        System.out.println("Model: " + car.getModel());
        System.out.println("Year: " + car.getYear());
        System.out.println("Doors: " + car.getDoors());
        System.out.println("Color: " + car.getColor());
        System.out.println("Convertible: " + car.isConvertible());
        car.describeCar();

        Car mercedes = new Car();
        mercedes.setMake("Mercedes");
        mercedes.setModel("S-Class");
        mercedes.setYear(2021);
        mercedes.setDoors(4);
        mercedes.setColor("White");
        mercedes.setConvertible(false);
        mercedes.describeCar();
        
    }
}
