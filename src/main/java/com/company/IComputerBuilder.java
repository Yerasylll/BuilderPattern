package com.company;

public interface IComputerBuilder {
    IComputerBuilder setBrand(String brand);
    IComputerBuilder setStorage(int storage);
    IComputerBuilder setRAM(int ram);
    IComputerBuilder setOS(String os);
    IComputerBuilder setPrice(int price);
    IComputerBuilder setCPU(String cpu);

    Laptop build();
}
