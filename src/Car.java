public class Car {
    private Route route;
    private int numberOfPassengers;
    private int counter = 0;

    public Car() {
    }

    public Car(Route route, int numberOfPassengers) throws IllegalArgumentException{
        this.route = route;
        if (numberOfPassengers <= 0)
            throw new IllegalArgumentException("Maximum number of passengers must be bigger than zero.");
        this.numberOfPassengers = numberOfPassengers;
    }

    public void incrementCounter(){
        counter++;
    }

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public int getNumberOfPassengers() {
        return numberOfPassengers;
    }

    public void setNumberOfPassengers(int numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
    }

    public int getCounter() {
        return counter;
    }
}
