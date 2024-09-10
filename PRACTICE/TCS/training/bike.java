package PRACTICE.TCS.training;

import java.util.Scanner;

public class bike {
    int id;
    String name;
    double price;
    double mileage;

    // parameterised constrictor
    public bike(int id, String name, double price, double mileage) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.mileage = mileage;
    }

    // getters and setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getMileage() {
        return mileage;
    }

    // setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setMileage(double mileage) {
        this.mileage = mileage;
    }

    // method to find bike with max price
    public static bike findBikeWIthMaxPrice(bike[] bikes) {
        bike maxPrice = bikes[0];
        for (int i = 0; i < bikes.length; i++) {
            if (bikes[i].getPrice() > maxPrice.getPrice()) {
                maxPrice = bikes[i];
            }
        }
        return maxPrice;
    }

    public class drWIthHighestFeeOop {
        // class bike
        public static void main(String[] args) {
            // write a Java code that defines a Bike class with the specified attributes,
            // getters and setters, a parameterized constructor, and a static method to find
            // the bike with the maximum price from an array of Bike objects.

            // Scanner class to get user input
            Scanner sc = new Scanner(System.in);
            bike[] bikes = new bike[2];
            for (int i = 0; i < bikes.length; i++) {
                int id = sc.nextInt();
                sc.nextLine();
                String name = sc.nextLine();
                double price = sc.nextDouble();
                sc.nextLine();
                double mileage = sc.nextDouble();
                sc.nextLine();
                bikes[i] = new bike(id, name, price, mileage);
            }

            bike result = findBikeWIthMaxPrice(bikes);
            if (result != null) {
                System.out.println(result.getId());
                System.out.println(result.getName());
                System.out.println(result.getPrice());
                System.out.println(result.getMileage());
            }
            sc.close();
        }
    }
}
