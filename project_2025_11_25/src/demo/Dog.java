package demo;

public class Dog extends Animal{
    static {
        System.out.println("static :: Dog");
    }

    {
        System.out.println("real :: Dog");
    }
    public Dog(String name, int age){
        super(name,age);
        System.out.println("Dog()");
    }
    public void bark(){
        System.out.println(this.name + "正在叫......");
    }
}
