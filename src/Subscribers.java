public class Subscribers extends Passenger {

    public Subscribers(String name, String id) {
        super(name, id);
    }

    @Override
    public void reserveCar(Car car) throws IllegalArgumentException {
        if (car.getMaxCapacity() == 0) {
            throw new IllegalArgumentException("Car " + car.getCode() + " is full ");
        }

        setReservedCar(car);
        double price = car.getRoute().getPrice();
        setTripCost(price - (price * 0.5));
    }

    @Override
    public void displayInfo() {
        System.out.println("=*=*=*=*= Subscribers =*=*=*=*=");
        super.displayInfo();
    }
}

