class myArray<E>{
    public Object[] array = new Object[10];

    public void setValue(int pos, Object val){
        array[pos] = val;
    }

    public E getValue(int pos){
        return (E)array[pos];
    }
}
public class Main {
    public static void main(String[] args) {
//        1.装箱操作
//        int a = 10;
//        Integer i1 = Integer.valueOf(a);
//        Integer i2 = 10;
//        System.out.println(i1);
//        System.out.println(i2);
//        2.拆箱操作
//        Integer i1 = 10;
//        int i2 = i1;
//        int i3 = i1.intValue();
//        double i4 = i1.doubleValue();
//        System.out.println(i1);
//        System.out.println(i2);
//        System.out.println(i3);
//        System.out.println(i4);
//        3.装箱源码展示
//        Integer a = 100;
//        Integer b = 100;
//        System.out.println(a == b);
//        Integer c = 200;
//        Integer d = 200;
//        System.out.println(c == d);
//        4.引出泛型
//        myArray obj = new myArray();
//        obj.setValue(0, 10);
//        obj.setValue(1, "hello");
//
//        System.out.println(obj.getValue(0));
//        System.out.println(obj.getValue(1));
//        5.泛型应用
        myArray<Integer> myArray = new myArray<>();
        myArray.setValue(0, 10);
        myArray.setValue(1, 20);
        myArray.setValue(2, 30);

        Integer a = myArray.getValue(0);
        Integer b = myArray.getValue(1);
        Integer c = myArray.getValue(2);

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        myArray<String> arr = new myArray<>();
        arr.setValue(0,"hello");
        arr.setValue(1," world");

        String s1 =  arr.getValue(0);
        String s2 =  arr.getValue(1);
        System.out.println(s1 + s2);
    }
}