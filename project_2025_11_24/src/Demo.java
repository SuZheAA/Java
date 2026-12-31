class student{
    private String name;
    private String gender;
    private int age;
    private double score;
    private static String className;

    //构造代码块
    public student() {
        System.out.println("I am Student init()!");
    }

    //实例代码块
    {
        this.name = "bit";
        this.age = 12;
        this.gender = "man";
        System.out.println("I am instance init()!");
    }

    //静态代码块
    static{
        className = "113";
        System.out.println("I am static init()!");
    }

    public void show(){
        System.out.println("name: "+name+" age: "+age+" gender: "+gender+" class:"+className);
    }
}
public class Demo {
    public static void main(String[] args) {
        student s1 = new student();
//        s.show();
        System.out.println("=================");
        student s2 = new student();
    }
}
