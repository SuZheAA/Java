public class Main {
    public static void main(String[] args) {
//        1.测试四则运算符
//        int a = 20;
//        int b = 10;
//        System.out.println(a + b);
//        System.out.println(a - b);
//        System.out.println(a * b);
//        System.out.println(a / b);
//        System.out.println(a % b);
//        2.除法和取模右操作数不能为0
//        int a = 1;
//        int b = 0;
//        System.out.println(a / b);
//        3.小数取模运算
//        System.out.println(11.5 % 2.0);
//        4.增量操作符测试
//        int a = 1;
//        a += 2;
//        System.out.println(a);
//        a -= 1;
//        System.out.println(a);
//        a *= 3;
//        System.out.println(a);
//        a /= 3;
//        System.out.println(a);
//        a %= 3;
//        System.out.println(a);
//        5.自增自减操作符
//        int a = 1;
//        a++;
//        System.out.println(a++);
//        System.out.println(a);
//        ++a;
//        System.out.println(++a);
//        System.out.println(a);
//        6.关系运算符测试
//        int a = 10;
//        int b = 20;
//        System.out.println(a == b);
//        System.out.println(a != b);
//        System.out.println(a < b);
//        System.out.println(a > b);
//        System.out.println(a <= b);
//        System.out.println(a >= b);
//        7.逻辑与测试
//        int a = 1;
//        int b = 2;
//        System.out.println(a == 1 && b == 2);
//        System.out.println(a == 1 && b > 100);
//        System.out.println(a > 100 && b == 2);
//        System.out.println(a > 100 && b > 100);
//        8.逻辑或测试
//        int a = 1;
//        int b = 2;
//        System.out.println(a == 1 || b == 2);
//        System.out.println(a == 1 || b > 100);
//        System.out.println(a > 100 || b == 2);
//        9.逻辑非测试
//        int a = 1;
//        System.out.println(!(a == 1));
//        System.out.println(!(a != 1));
//        10.按位与计算
//        int a = 10;
//        int b = 20;
//        System.out.println(a & b);
//        11.按位或测试
//        int a = 10;
//        int b = 20;
//        System.out.println(a | b);
//        12.按位取反测试
//        int a = 0xf;
//        System.out.printf("%x\n", ~a);
//        13.按位异或测试
//        int a = 0x1;
//        int b = 0x2;
//        System.out.printf("%x\n", a ^ b);
//        14.左移操作符测试
//        int a = 0x10;
//        System.out.printf("%x\n", a << 1);
//        15.右移操作符测试
//        int a = 0x10;
//        System.out.printf("%x\n", a >> 1);
//        int b = 0xffff0000;
//        System.out.printf("%x\n", b >> 1);
//        16.无符号右移操作符测试
//        int a = 0xffffffff;
//        17.条件运算符测试
        int a = 10;
        int b = 20;
        int max = a > b ? a : b;
        System.out.println(max);
    }
}