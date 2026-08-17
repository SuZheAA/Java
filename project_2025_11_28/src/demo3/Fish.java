package demo3;

public class Fish extends Animal implements ISwimming{
    public Fish(String name, int age) {
        super(name, age);
    }
    @Override
    public void eat() {
        System.out.println("Fish.eat()......");
    }
    public void swim(){
        System.out.println("Fish.swim()......");
    }
}
