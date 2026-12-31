package demo;

public class Test {
    public static void main(String[] args) {
//        Dog dog = new Dog("旺财", 10);
//        func(dog);
//        System.out.println("=============");
//        Bird bird = new Bird("小鸟", 2);
//        func(bird);
        Animal animal = new Bird("小鸟", 2);
        Bird bird = (Bird)animal;
        bird.fly();
        System.out.println("===============");
        Animal animal2 = new Dog("旺财", 10);
        if(animal2 instanceof Bird){
            Bird bird2 = (Bird)animal2;
            bird2.fly();
        }else{
            System.out.println("animal2 is not Bird!");
        }
    }

    public static void func(Animal animal){
        animal.eat();
    }
}
