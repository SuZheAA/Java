package Laptop;

public class Test {
    public static void main(String[] args) {
        Computer computer = new Computer();
        computer.open();
        computer.UseUSBDevice(new Mouse());
        computer.UseUSBDevice(new KeyBoard());
        computer.close();
    }
}
