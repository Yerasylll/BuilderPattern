package com.company;

public class Director {

    public Laptop defaultComputer(IComputerBuilder builder) {
        builder.setBrand("MacBook")
                .setCPU("M2")
                .setOS("MacOS")
                .setStorage(256);
        return builder.build();
    }
}
