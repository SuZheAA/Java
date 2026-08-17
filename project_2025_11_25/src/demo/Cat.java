package demo;

public class Cat extends Animal{
    static {
        System.out.println("static :: Cat");
    }

    {
        System.out.println("real :: Cat");
    }
    public Cat(String name, int age){
        super(name,age);
        System.out.println("Cat()");
    }
    public void meow(){
        System.out.println(this.name + "正在叫......");
    }
}
