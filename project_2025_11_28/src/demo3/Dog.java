package demo3;

import java.util.Objects;

public class Dog extends Animal implements IRunning, ISwimming{
    public Dog(String name, int age) {
        super(name, age);
    }
    @Override
    public void eat() {
        System.out.println("Dog.eat()......");
    }

    public void bark() {
        System.out.println("Dog.bark()......");
    }

    @Override
    public void run() {
        System.out.println("Dog.run()......");
    }

    @Override
    public void swim() {
        System.out.println("Dog.swim()......");
    }

    @Override
    public boolean equals(Object obj){
        if(obj == null || getClass() != obj.getClass()){
            return false;
        }
        Dog dog = (Dog)obj;
        return this.name.equals(dog.name) && this.age == dog.age;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
