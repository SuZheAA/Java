package demo2;

import demo.Shape;

public interface IShape {
//    void draw();
//    public abstract void getArea( double a);
//    private void calArea(double a);
//    void draw(){
//        System.out.println("draw().......");
//    }
    void draw();
    void getArea( double a);
    double a = 3.0;
    //default void calArea() {
    static void calArea(){
        System.out.println("calArea()......");
    }
//    public IShape(){
//
//    }
//    {}
//    public static void main(String[] args) {
//    Shape shape = new Shape();
//    }
}
