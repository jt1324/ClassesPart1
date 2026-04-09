public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        System.out.println("Make: " + car.getMake());
        System.out.println("Model: " + car.getModel());
        System.out.println("Year: " + car.getYear());
        System.out.println("Doors: " + car.getDoors());
        System.out.println("Color: " + car.getColor());
        System.out.println("Convertible: " + car.isConvertible());
        car.describeCar();
    }
}
