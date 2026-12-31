package demo;

public class Animal {
    static {
        System.out.println("static :: Animal");
    }

    {
        System.out.println("real :: Animal");
    }
    public Animal(String name, int age){
        this.name = name;
        this.age = age;
        System.out.println("Animal()");
    }
    public String name;
    public int age;
    public void eat(){
        System.out.println(this.name + "正在吃......");
    }
}
