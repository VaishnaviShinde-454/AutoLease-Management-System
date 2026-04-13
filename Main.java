import java.util.*;

// Car Class
class Car {
    private String carId;
    private String brand;
    private String model;
    private double pricePerDay;
    private boolean isAvailable;

    public Car(String carId, String brand, String model, double pricePerDay) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.pricePerDay = pricePerDay;
        this.isAvailable = true;
    }

    public String getCarId() { return carId; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public boolean isAvailable() { return isAvailable; }

    public double calculatePrice(int days) {
        return pricePerDay * days;
    }

    public void rent() { isAvailable = false; }
    public void returnCar() { isAvailable = true; }

    public void display() {
        System.out.println(carId + " - " + brand + " " + model +
                " | Rs." + pricePerDay + "/day | Available: " + isAvailable);
    }
}

// Customer Class
class Customer {
    private String name;

    public Customer(String name) {
        this.name = name;
    }

    public String getName() { return name; }
}

// Rental Class
class Rental {
    private Car car;
    private Customer customer;

    public Rental(Car car, Customer customer) {
        this.car = car;
        this.customer = customer;
    }

    public Car getCar() { return car; }
    public Customer getCustomer() { return customer; }
}

// Main System
class AutoLeaseSystem {
    private List<Car> cars = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    public void addCar(Car car) {
        cars.add(car);
    }

    // LOGIN SYSTEM
    public String login(Scanner sc) {
        System.out.println("===== AutoLease Login =====");
        System.out.print("Username: ");
        String user = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        if (user.equals("admin") && pass.equals("admin123")) {
            return "admin";
        } else if (user.equals("user") && pass.equals("user123")) {
            return "user";
        } else {
            return "invalid";
        }
    }

    // MENU
    public void menu(String role, Scanner sc) {
        while (true) {
            System.out.println("\n===== AutoLease Management System =====");
            System.out.println("1. Rent Car");
            System.out.println("2. Return Car");

            if (role.equals("admin")) {
                System.out.println("3. View All Cars");
                System.out.println("4. Exit");
            } else {
                System.out.println("3. Exit");
            }

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            // RENT CAR
            if (choice == 1) {
                System.out.print("Enter your name: ");
                String name = sc.nextLine();

                System.out.println("\nAvailable Cars:");
                boolean available = false;

                for (Car car : cars) {
                    if (car.isAvailable()) {
                        car.display();
                        available = true;
                    }
                }

                if (!available) {
                    System.out.println("No cars available.");
                    continue;
                }

                System.out.print("Enter Car ID: ");
                String id = sc.nextLine();

                System.out.print("Enter number of days: ");
                int days = sc.nextInt();
                sc.nextLine();

                if (days <= 0) {
                    System.out.println("Invalid days.");
                    continue;
                }

                Car selected = null;

                for (Car car : cars) {
                    if (car.getCarId().equalsIgnoreCase(id) && car.isAvailable()) {
                        selected = car;
                        break;
                    }
                }

                if (selected != null) {
                    double total = selected.calculatePrice(days);
                    System.out.println("Total Price: Rs." + total);

                    System.out.print("Confirm (Y/N): ");
                    String confirm = sc.nextLine();

                    if (confirm.equalsIgnoreCase("Y")) {
                        Customer customer = new Customer(name);
                        rentals.add(new Rental(selected, customer));
                        selected.rent();
                        System.out.println("Car rented successfully!");
                    } else {
                        System.out.println("Cancelled.");
                    }
                } else {
                    System.out.println("Invalid Car ID.");
                }
            }

            // RETURN CAR
            else if (choice == 2) {
                System.out.print("Enter Car ID to return: ");
                String id = sc.nextLine();

                Car carToReturn = null;

                for (Car car : cars) {
                    if (car.getCarId().equalsIgnoreCase(id) && !car.isAvailable()) {
                        carToReturn = car;
                        break;
                    }
                }

                if (carToReturn != null) {
                    carToReturn.returnCar();
                    System.out.println("Car returned successfully!");
                } else {
                    System.out.println("Invalid Car ID or not rented.");
                }
            }

            // ADMIN VIEW
            else if (role.equals("admin") && choice == 3) {
                System.out.println("\nAll Cars:");
                for (Car car : cars) {
                    car.display();
                }
            }

            // EXIT
            else if ((role.equals("admin") && choice == 4) ||
                     (role.equals("user") && choice == 3)) {
                System.out.println("Thank you for using AutoLease System!");
                break;
            }

            else {
                System.out.println("Invalid choice.");
            }
        }
    }
}

// MAIN CLASS
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AutoLeaseSystem system = new AutoLeaseSystem();

        // Add Cars
        system.addCar(new Car("C001", "Toyota", "Camry", 3000));
        system.addCar(new Car("C002", "Honda", "Accord", 3500));
        system.addCar(new Car("C003", "Mahindra", "Thar", 6000));

        // Login
        String role = system.login(sc);

        if (role.equals("invalid")) {
            System.out.println("Invalid login!");
        } else {
            System.out.println("Login successful as " + role);
            system.menu(role, sc);
        }
    }
}
