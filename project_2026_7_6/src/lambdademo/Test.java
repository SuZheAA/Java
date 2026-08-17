package lambdademo;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.function.Consumer;

@FunctionalInterface
interface IA{
    void test();
    default void test2(){

    }
    public static void test3(){

    }
}

//无返回值无参数
@FunctionalInterface
interface NoParameterNoReturn {
    void test();
}
//无返回值一个参数
@FunctionalInterface
interface OneParameterNoReturn {
    void test(int a);
}
//无返回值多个参数
@FunctionalInterface
interface MoreParameterNoReturn {
    void test(int a,int b);
}
//有返回值无参数
@FunctionalInterface
interface NoParameterReturn {
    int test();
}
//有返回值一个参数
@FunctionalInterface
interface OneParameterReturn {
    int test(int a);
}
//有返回值多参数
@FunctionalInterface
interface MoreParameterReturn {
    int test(int a,int b);
}

public class Test {
    public static void main1(String[] args) {
//        NoParameterNoReturn noParameterNoReturn = new NoParameterNoReturn() {
//            @Override
//            public void test() {
//                System.out.println("Override");
//            }
//        };
//        noParameterNoReturn.test();
//        System.out.println("====================");
//        NoParameterNoReturn noParameterNoReturn2 = () ->{
//            System.out.println("Override");
//        };
//        noParameterNoReturn2.test();
        int a = 10;
//        a = 9;
        PriorityQueue<Integer> pq = new PriorityQueue<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
//                a = 9;
                System.out.println(a);
                return o1.compareTo(o2);
            }
        });
        PriorityQueue<Integer> pq2 = new PriorityQueue<>((o1, o2) -> o1.compareTo(o2));
    }

    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("abcd");
        list.add("abcde");
        list.add("hello");
        list.forEach(new  Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });
        System.out.println("===========");
        list.forEach(s -> System.out.println(s));
    }
}
