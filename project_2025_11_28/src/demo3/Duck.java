package demo3;

public class Duck extends Animal implements IRunning, ISwimming, IFlying{
    public Duck(String name, int age){
        super(name,age);
    }
    public void eat(){
        System.out.println("Duck.eat()......");
    }

    @Override
    public void fly() {
        System.out.println("Duck.fly()......");
    }

    @Override
    public void run() {
        System.out.println("Duck.run()......");
    }

    @Override
    public void swim() {
        System.out.println("Duck.swim()......");
    }
}
