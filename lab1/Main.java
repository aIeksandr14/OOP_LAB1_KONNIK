package lab1;

public class Main {
    public static void main(String[] args) {
        Date birth = new Date(24, 1, 2008);
        Person owner = new Person("Oleksandr", "Konnik", birth);
        Car myCar = new Car("Toyota Camry", CarType.SEDAN, owner);
        Date serviceDate1 = new Date(10, 8, 2025);
        Date serviceDate2 = new Date(20, 9, 2025);
        Service oilChange = new Service("Oil Change", 1200.50, serviceDate1);
        Service tireReplacement = new Service("Tire Replacement", 3400.00, serviceDate2);

        myCar.addService(oilChange);
        myCar.addService(tireReplacement);

        System.out.println("=== Full Car Info ===");
        myCar.printFullInfo();

        System.out.println("\n=== Short Info ===");
        myCar.printShortInfo();
    }
}
