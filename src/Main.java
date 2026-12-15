public class Main {
    public static void main(String[] args) {

        // Creating Routes
        Route riyadhToAbha = new Route("Riyadh", "Abha", 500);
        Route riyadhToMalham = new Route("Riyadh", "Malham", 50);

        // Creating Cars
        Car mustang = new Car("Mustang-21TTU", riyadhToAbha, 1);
        Car elentra = new Car("Elentra-2321BEW", riyadhToMalham, 4);
        Car suburban = new Car("Suburban-443TVA", riyadhToAbha, 8);
        try {
            Car Bicycle = new Car("Bicycle", riyadhToAbha, 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Creating Passengers
        Subscriber subscriber = new Subscriber("Mohannad", "1");
        NonSubscriber nonSubscriber = new NonSubscriber("Saad", "2", true);
        NonSubscriber nonSubscriberNoCupon = new NonSubscriber("Khalid", "3", false);

        try {
            subscriber.reserveCar(elentra);
            subscriber.reserveCar(suburban);
            subscriber.reserveCar(mustang);
            subscriber.reserveCar(mustang);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        subscriber.displayInformation();

        System.out.println();

        nonSubscriber.reserveCar(elentra);
        nonSubscriber.reserveCar(suburban);
        nonSubscriber.displayInformation();

        System.out.println();

        nonSubscriberNoCupon.reserveCar(elentra);
        nonSubscriberNoCupon.reserveCar(suburban);
        nonSubscriberNoCupon.displayInformation();


        // Creating an array of Passengers
        Passenger[] passengers = {new Subscriber("Omar", "32"), new NonSubscriber("Thamer", "44", true)};

        passengers[0].reserveCar(suburban);
        passengers[0].displayInformation();

        passengers[1].reserveCar(suburban);
        passengers[1].displayInformation();


    }
}