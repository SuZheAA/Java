package Laptop;

public class KeyBoard implements USB{

    @Override
    public void openDevice() {
        System.out.println("Open KeyBoard......");
    }

    @Override
    public void closeDevice() {
        System.out.println("Close KeyBoard......");
    }

    public void Tap(){
        System.out.println("Tap KeyBoard......");
    }
}
