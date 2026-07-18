package org.officeflow.laptop;

public class Laptop {
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getRAM() {
        return RAM;
    }

    public void setRAM(String RAM) {
        this.RAM = RAM;
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    private String brand;
    private String RAM;
    private String processor;

    public void displayLaptop(){
        System.out.println("***********LAPTOP*********");
        System.out.println("Brand : " + this.brand);
        System.out.println("RAM : " + this.RAM );
        System.out.println("Processor : " + this.processor);
    }
}
