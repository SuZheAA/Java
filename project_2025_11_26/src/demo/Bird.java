package demo;

public class Bird extends Animal {

    public Bird(String name, int age) {
        super(name, age);
    }

    public void fly(){
        System.out.println(this.name + " is flying......");
    }

    @Override
    public void eat(){
        System.out.println(this.name + " is eating birdfood");
    }
}
