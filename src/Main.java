public class Main {
    public static void main(String[] args) {

        // Creating Routes
        Route riyadhToAbha = new Route("Riyadh", "Abha", 500);
        Route riyadhToMalham = new Route("Riyadh", "Malham", 50);

        // Creating Cars
        Car mustang = new Car(riyadhToAbha, 1);
        Car elentra = new Car(riyadhToMalham, 4);
        Car suburban = new Car(riyadhToAbha, 8);
        try {
            Car Bicycle = new Car(riyadhToAbha, 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Creating Passengers
        Subscriber subscriber = new Subscriber("Mohannad", "1");
        NonSubscriber nonSubscriber = new NonSubscriber("Saad", "2", true);
        NonSubscriber nonSubscriberNoCupon = new NonSubscriber("Khalid", "3", false);

        subscriber.reserveCar(elentra);
        subscriber.reserveCar(mustang);
        subscriber.reserveCar(mustang);
        subscriber.reserveCar(suburban);
        subscriber.displayInformation();

        System.out.println();

        nonSubscriber.reserveCar(elentra);
        nonSubscriber.reserveCar(suburban);
        nonSubscriber.displayInformation();

        System.out.println();

        nonSubscriberNoCupon.reserveCar(elentra);
        nonSubscriberNoCupon.reserveCar(suburban);
        nonSubscriberNoCupon.displayInformation();


    }
}