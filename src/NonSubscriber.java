public class NonSubscriber extends Passenger {
    private boolean hasCupon;

    public NonSubscriber(String name, String id, boolean hasCupon) {
        super(name, id, 0);
        this.hasCupon = hasCupon;
    }

    @Override
    public void reserveCar(Car car) throws IllegalStateException {
        double discount = 0;

        if (car.getMaxNumberOfPassengers() > car.getCounter()) {
            car.incrementCounter();
            if (hasCupon) {
                discount = 0.1;
            }
            setCost(getCost() + car.getRoute().getPrice() - (car.getRoute().getPrice() * discount));
            super.setCar(car);
            getHistory().add(car);
            System.out.println("Your order is approved.");
            System.out.println("Seat left " + car.getMaxNumberOfPassengers() + "/" + (car.getMaxNumberOfPassengers() - car.getCounter()));
        } else {
            throw new IllegalStateException("Sorry car is full, try another car.");
        }
    }

    @Override
    public void displayInformation() {
        System.out.println("Name: " + getName());
        System.out.println("is Subscriber: false");
        System.out.println("has a cupon: " + hasCupon);
        System.out.println("Trips cost: " + getCost());
        printHistory();
        System.out.println("=======");

    }

    public boolean hasCupon() {
        return hasCupon;
    }

    public void setHasCupon(boolean hasCupon) {
        this.hasCupon = hasCupon;
    }
}
