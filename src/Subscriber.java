public class Subscriber extends Passenger {

    public Subscriber(String name, String id) {
        super(name, id, 0);
    }

    @Override
    public void reserveCar(Car car) throws IllegalStateException{
        if (car.getMaxNumberOfPassengers() > car.getCounter()) {
            car.incrementCounter();
            setCost(getCost() + car.getRoute().getPrice() * 0.5);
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
        System.out.println("==============");
        System.out.println("Name: " + getName());
        System.out.println("is Subscriber: True");
        System.out.println("Trips cost: " + getCost());
        printHistory();
        System.out.println("=============");
    }
}
