package demo;

public abstract class Shape {
    public abstract void draw();
    //private abstract void draw();
    abstract void calcArea();

    public double getArea() {
        return area;
    }

    //abstract final void methodA();
    //abstract public static void methodB();

    protected double area;
}

