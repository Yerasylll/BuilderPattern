package com.company;

public class ConcreteLaptopBuilder implements IComputerBuilder {

    private String brand;
    private String OS;
    private String CPU;
    private int RAM;
    private int storage;
    private int price;

    @Override
    public IComputerBuilder setBrand(String brand) {
        this.brand = brand;
        return this;
    }

    @Override
    public IComputerBuilder setStorage(int storage) {
        this.storage = storage;
        return this;
    }

    @Override
    public IComputerBuilder setRAM(int ram) {
        this.RAM = ram;
        return this;
    }

    @Override
    public IComputerBuilder setOS(String os) {
        this.OS = os;
        return this;
    }

    @Override
    public IComputerBuilder setPrice(int price) {
        this.price = price;
        return this;
    }

    public ConcreteLaptopBuilder() {}

    public ConcreteLaptopBuilder(IComputerBuilder builder) {
        builder.setBrand(this.brand);
        builder.setOS(this.OS);
        builder.setCPU(this.CPU);
        builder.setRAM(this.RAM);
        builder.setStorage(this.storage);
        builder.setPrice(this.price);
    }

    @Override
    public IComputerBuilder setCPU(String cpu) {
        this.CPU = cpu;
        return this;
    }

    @Override
    public Laptop build() {
        return new Laptop(brand, CPU, OS, storage, RAM, price);
    }
}
