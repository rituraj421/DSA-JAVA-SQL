package PRACTICE.TCS.training;

import java.util.Scanner;

class Vehicle {
    int number;
    String name;
    double price;

    public Vehicle(int number, String name, double price) {
        this.number = number;
        this.name = name;
        this.price = price;
    }

    // getters
    public int getNumber() {
        return number;
    }

    public String getname() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // setters (optional)
    public void setNumber(int number) {
        this.number = number;
    }

    public void setname(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // method to find the vehicle with max price;
    public static Vehicle findVehicleWithMaxPrice(Vehicle[] v) {
        Vehicle maxPrice = v[0];
        for (Vehicle a : v) {
            if (a.getPrice() > maxPrice.getPrice()) {
                maxPrice = a;
            }
        }
        return maxPrice;
    }
}

public class search {
    public static void main(String[] args) {
        // create a class Vehicle , with below attributes, int number, zstring name, and
        // double price
        // write getters and setters and parameterised constructoe , create a class
        // search with main method , implement two static methods,find vehicle with max
        // price and searchvehicle by name ,

        // Scanner class to take imnput from user;

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // creating a Vehicle array object
        Vehicle[] v = new Vehicle[n];
        for (int i = 0; i < v.length; i++) {
            int number = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            double price = sc.nextDouble();

            v[i] = new Vehicle(number, name, price);
        }

        Vehicle maxPrice = Vehicle.findVehicleWithMaxPrice(v);
        System.out.println("Vehicle with max price is: " + maxPrice.getname() + " " + maxPrice.getPrice());
        sc.close();
    }
}
