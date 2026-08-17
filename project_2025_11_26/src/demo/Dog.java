package demo;

public class Dog extends Animal{

    public Dog(String name, int age) {
        super(name, age);
    }

    public void bark(){
        System.out.println(this.name + " is barking......");
    }

    @Override
    public void eat(){
        System.out.println(this.name + " is eating dogfood");
    }
}
