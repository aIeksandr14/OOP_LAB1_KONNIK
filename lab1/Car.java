package lab1;

import java.util.ArrayList;
import java.util.List;

public class Car {
    private String model;
    private CarType carType;
    private Person owner;
    private List<Service> services;

    public Car() {
        this.model = "";
        this.carType = CarType.SEDAN;
        this.owner = new Person();
        this.services = new ArrayList<>();
    }

    public Car(String model, CarType carType, Person owner) {
        this.model = model;
        this.carType = carType;
        this.owner = owner;
        this.services = new ArrayList<>();
    }

    public void addService(Service service) {
        services.add(service);
    }

    public double getTotalServiceCost() {
        double total = 0;
        for (Service s : services) {
            total += s.getPrice();
        }
        return total;
    }

    public void printFullInfo() {
        System.out.println("Car model: " + model);
        System.out.println("Car type: " + carType);
        System.out.println("Owner info:");
        owner.printInfo();
        System.out.println("Services:");
        for (Service s : services) {
            s.printInfo();
        }
        System.out.println("Total cost of services: " + getTotalServiceCost());
    }

    public void printShortInfo() {
        System.out.println("Model: " + model +
                ", Owner: " + owner.getName() +
                ", Total service cost: " + getTotalServiceCost());
    }

    // Getters and Setters
    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public CarType getCarType() {
        return carType;
    }

    public void setCarType(CarType carType) {
        this.carType = carType;
    }

    public Person getOwner() {
        return owner;
    }

    public void setOwner(Person owner) {
        this.owner = owner;
    }

    public List<Service> getServices() {
        return services;
    }

    public void setServices(List<Service> services) {
        this.services = services;
    }
}
