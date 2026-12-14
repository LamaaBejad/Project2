
public class Main {
    public static void main(String[] args) {
        Route route1 = new Route("Jeddah", "Makkah", 40);
        Route route2 = new Route("Riyadh", "Diriyah", 60);

        Car car1 = new Car("C101", route1, 4);
        Car car2 = new Car("C102", route2, 0);

        Passenger[] passengers = new Passenger[2];
        passengers[0] = new Subscribers("Lama", "P1");
        passengers[1] = new NonSubscribers("Sara", "P2", true);

        Car[] cars = {car1, car2};

        System.out.println();

        for (int i = 0; i < passengers.length; i++) {

            try {
                passengers[i].reserveCar(cars[i]);
                System.out.println(passengers[i].getName() + " reserved car " + cars[i].getCode());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println();

        for (int i = 0; i < passengers.length; i++) {
            passengers[i].displayInfo();
            System.out.println();
        }
    }
}
