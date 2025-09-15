package com.company;

public class Main {
    public static void main(String[] args) {

        IComputerBuilder builder = new ConcreteLaptopBuilder();
        Director director = new Director();
        Laptop laptopMac = director.defaultComputer(builder.setPrice(999));

        System.out.println(laptopMac);

        Laptop laptopDell = new ConcreteLaptopBuilder()
                            .setBrand("Dell")
                            .setOS("Linux")
                            .setCPU("Intel Core i9")
                            .build();

        System.out.println(laptopDell);

        Laptop laptopHP = new ConcreteLaptopBuilder(builder)
                .setBrand("HP")
                .setOS("Windows")
                .setCPU("Intel Core i7")
                .setPrice(790)
                .setRAM(16)
                .build();

        System.out.println(laptopHP);
    }
}