public class Car {
    private Route route;
    private int maxNumberOfPassengers;
    private int counter = 0;

    public Car() {
    }

    public Car(Route route, int maxNumberOfPassengers) throws IllegalArgumentException{
        this.route = route;
        if (maxNumberOfPassengers <= 0)
            throw new IllegalArgumentException("Maximum number of passengers must be bigger than zero.");
        this.maxNumberOfPassengers = maxNumberOfPassengers;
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

    public int getMaxNumberOfPassengers() {
        return maxNumberOfPassengers;
    }

    public void setMaxNumberOfPassengers(int maxNumberOfPassengers) {
        this.maxNumberOfPassengers = maxNumberOfPassengers;
    }

    public int getCounter() {
        return counter;
    }
}
