public class Main {
    public static void main(String[] args) {
        Dog dog1 = new Dog();
        dog1.Name = "阿黄";
        dog1.Color = "黑黄";
        dog1.bark();
        dog1.wag();
        System.out.println(dog1.Name);
        System.out.println(dog1.Color);

        Dog dog2 = new Dog();
        dog2.Name = "赛虎";
        dog2.Color = "棕色";
        dog2.bark();
        dog2.wag();
        System.out.println(dog2.Name);
        System.out.println(dog2.Color);
    }
}