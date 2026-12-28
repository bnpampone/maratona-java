package main.java.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.exercises;

public class Computer {
    public static void main(String[] args) {
    Computer computer = ComputerBuilder.builder().brand("Dell").processor("Intel i7").ram(16).storage(512).price(4500D).build();
        System.out.println(computer);
    }


    private String brand;
    private String processor;
    private int ram;
    private int storage;
    private double price;

    private Computer(String brand, String processor, int ram, int storage, double price) {
        this.brand = brand;
        this.processor = processor;
        this.ram = ram;
        this.storage = storage;
        this.price = price;
    }


    public static final class ComputerBuilder {
        private String brand;
        private String processor;
        private int ram;
        private int storage;
        private double price;

        private ComputerBuilder() {
        }

        public static ComputerBuilder builder() {
            return new ComputerBuilder();
        }

        public ComputerBuilder brand(String brand) {
            this.brand = brand;
            return this;
        }

        public ComputerBuilder processor(String processor) {
            this.processor = processor;
            return this;
        }

        public ComputerBuilder ram(int ram) {
            this.ram = ram;
            return this;
        }

        public ComputerBuilder storage(int storage) {
            this.storage = storage;
            return this;
        }

        public ComputerBuilder price(double price) {
            this.price = price;
            return this;
        }

        public Computer build() {
            return new Computer(brand, processor, ram, storage, price);
        }
    }

    @Override
    public String toString() {
        return "Computer{" +
                "brand='" + brand + '\'' +
                ", processor='" + processor + '\'' +
                ", ram=" + ram +
                ", storage=" + storage +
                ", price=" + price +
                '}';
    }
}
