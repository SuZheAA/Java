package demo4;

//class OutClass{
//    public int data1 = 1;
//    private int data2 = 2;
//    public static int data3 = 3;
//
//    static class InnerClass{
//        public int data4 = 4;
//        private int data5 = 5;
//        public static int data6 = 6;
//
//        public void test(){
//            OutClass outClass = new OutClass();
//            System.out.println(outClass.data1);
//            System.out.println(outClass.data2);
//            System.out.println(outClass.data3);
//            System.out.println("test方法执行了");
//        }
//    }
//}

//class OutClass{
//    public int data1 = 1;
//    private int data2 = 2;
//    public static int data3 = 3;
//
//    class InnerClass{
//        public int data1 = 1000;
//        public int data4 = 4;
//        private int data5 = 5;
//        public static int data6 = 6;
//
//        public void test(){
//            System.out.println(data1);
//            System.out.println(this.data1);
//            System.out.println(OutClass.this.data1);
//            System.out.println(data2);
//            System.out.println(data3);
//            System.out.println(data4);
//            System.out.println(data5);
//            System.out.println(data6);
//            System.out.println("test方法执行了");
//        }
//    }
//}

//class out{
//    public void test(){
//        System.out.println("test1......");
//    }
//}

interface IA{
    void test();
}

public class Test {
//    public void testMethod(){
//        class Inner{
//            public int data1;
//            public void func(){
//                System.out.println("func");
//            }
//        }
//        Inner inner = new Inner();
//        inner.func();
//    }

    public static void main(String[] args) {
//        OutClass outClass = new OutClass();
//        OutClass.InnerClass innerclass = outClass.new InnerClass();
//        innerclass.test();
//        Test test = new Test();
//        test.testMethod();
//        new out(){
//            public void test(){
//                System.out.println("test2......");
//            }
//        }.test();
        new IA(){
            public void test(){
                System.out.println("test1......");
            }
        }.test();
    }
}
