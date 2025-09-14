package com.company;

public class Computer {
    private String brand;
    private String OS;
    private String CPU;
    private int RAM;
    private int storage;
    private int price;

    public Computer(String brand, String OS, String CPU, int RAM, int storage, int price) {
        this.brand = brand;
        this.OS = OS;
        this.CPU = CPU;
        this.RAM = RAM;
        this.storage = storage;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Computer{" +
                "brand='" + brand + '\'' +
                ", OS='" + OS + '\'' +
                ", CPU='" + CPU + '\'' +
                ", RAM=" + RAM +
                ", storage=" + storage +
                ", price=" + price +
                '}';
    }
}
