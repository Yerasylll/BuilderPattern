package com.company;

public class Main {
    public static void main(String[] args) {

        LaptopBuilder builder = new ConcreteLaptopBuilder();
        Director director = new Director();
        Laptop laptop = director.defaultComputer(builder.setPrice(1000));

        System.out.println(laptop);

        Laptop laptop2 = new ConcreteLaptopBuilder()
                            .setBrand("Dell")
                            .setOS("Linux")
                            .setCPU("Intel Core i9")
                            .build();
    }
}