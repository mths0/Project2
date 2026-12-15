import java.util.ArrayList;
import java.util.List;

public abstract class Passenger {
    private String name;
    private String id;
    private Car car;
    private double cost;
    private List<Car> history;


    public Passenger(String name, String id, double cost) {
        this.name = name;
        this.id = id;
        this.cost = cost;
        this.history = new ArrayList<>();
    }

    public abstract void reserveCar(Car car);

    public abstract void displayInformation();

    public void printHistory() {
        int counter = 1;
        System.out.println("==Trips History==");
        for (Car car : getHistory()) {
            System.out.println("Trip number "+ counter);
            System.out.println("Car Code: " + car.getCarCode());
            System.out.println("Form " + car.getRoute().getPickUpAddress());
            System.out.println("To " + car.getRoute().getDestinationAddress());
            System.out.println("Cost before discount " + car.getRoute().getPrice());
            System.out.println();
            counter++;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public List<Car> getHistory() {
        return history;
    }
}
