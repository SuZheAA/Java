package demo3;

public class Test {
    public static void main(String[] args) {
//        func1(new Duck("ducky", 3));
//        func1(new Dog("woofy", 2));
//        func1(new Fish("poofy", 1));
//        run(new Duck("ducky", 3));
//        swim(new Duck("ducky", 3));
//        fly(new Duck("ducky", 3));
//        run(new Dog("woofy", 2));
//        swim(new Dog("woofy", 2));
//        swim(new Fish("poofy", 1));
        Dog dog1 = new Dog("woofy", 10);
        Dog dog2 = new Dog("woofy", 10);
//        System.out.println(dog1 == dog2);
//        System.out.println(dog1.equals(dog2));
        System.out.println(dog1.hashCode());
        System.out.println(dog2.hashCode());
    }
    public static void func1(Animal animal){
        animal.eat();
    }
    public static void run(IRunning irun){
        irun.run();
    }
    public static void fly(IFlying ifly){
        ifly.fly();
    }
    public static void swim(ISwimming iswim) {
        iswim.swim();
    }
}
