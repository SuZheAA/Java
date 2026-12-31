package demo_2;

public class Derived extends Base{
    int c = 3;
    int a = 100;
    public Derived(){
        super();
        System.out.println("Derived构造方法");
    }
    public void func(){
        System.out.println(this.a);
        System.out.println(this.b);
        System.out.println(this.c);
        System.out.println(super.a);
        System.out.println(super.b);
    }
    public void testDerived(){
        System.out.println("testDerived()......");
    }
    public void testA(char a){
        System.out.println("testA(char a)......");
    }
    public void testB(){
        System.out.println("Derived:testB()......");
    }
    public void testC(){
        this.testB();
        super.testB();
    }
}
