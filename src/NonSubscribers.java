public class NonSubscribers extends Passenger {
    private boolean discountCoupon;

    public NonSubscribers(String name, String id, boolean discountCoupon) {
        super(name, id);
        this.discountCoupon = discountCoupon;
    }

    public boolean isDiscountCoupon() {
        return discountCoupon;
    }

    public void setDiscountCoupon(boolean discountCoupon) {
        this.discountCoupon = discountCoupon;
    }

    @Override
    public void reserveCar(Car car) throws IllegalArgumentException {
        if (car.getMaxCapacity() == 0) {
            throw new IllegalArgumentException("Car " + car.getCode() + " is full");
        }
        setReservedCar(car);
        double price = car.getRoute().getPrice();
        if (discountCoupon) {
            setTripCost(price - (price * 0.1));
        } else {
            setTripCost(price);
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("=*=*=*=*= Non-Subscribers =*=*=*=*=");
        super.displayInfo();
        if (discountCoupon) {
            System.out.println("Discount Coupon: Available (10% off)");
        } else {
            System.out.println("Discount Coupon: Not Available");
        }
    }
}
