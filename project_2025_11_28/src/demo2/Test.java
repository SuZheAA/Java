package demo2;

public class Test implements IShape{
//public class Test{
    public void draw(){
        System.out.println("实现draw()......");
    }
    public void getArea(double a){
        System.out.println("实现getArea(double a)......");
    }
    public static void main(String[] args) {
        Test test = new Test();
//        test.calArea();
        IShape.calArea();
//        System.out.println(IShape.a);
//        IShape.a = 2.0;
    }
}
