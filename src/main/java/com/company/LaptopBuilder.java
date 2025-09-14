package com.company;

public interface Builder {
    Builder setBrand(String brand);
    Builder setStorage(int storage);
    Builder setRAM(int ram);
    Builder setOS(String os);
    Builder setPrice(int price);
    Builder setCPU(String cpu);
}
