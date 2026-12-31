//import java.util.Scanner;
//import java.util.Random;
public class Main {
    public static void main(String[] args) {
//        1.顺序结构测试
//        System.out.println("aaa");
//        System.out.println("bbb");
//        System.out.println("ccc");
//        2.if测试
//        int score = 92;
//        if(score >= 90){
//            System.out.println("吃个大鸡腿!!!");
//        }
//        3.if-else测试
//        int score = 92;
//        if(score >= 90){
//            System.out.println("吃个大鸡腿!!!");
//        }else{
//            System.out.println("挨大嘴巴子!!!");
//        }
//        4.多个分支的if-else语句
//        int score = 92;
//        if(score >= 90){
//            System.out.println("优秀");
//        }else if(score >= 80 && score < 90){
//            System.out.println("良好");
//        }else if(score >= 70 && score < 80){
//            System.out.println("中等");
//        }else if(score >= 60 && score < 70){
//            System.out.println("及格");
//        }else if(score >= 0 && score < 60){
//            System.out.println("不及格");
//        }else{
//            System.out.println("错误数据");
//        }
//        5.判断数字奇偶性
//        int num = 10;
//        if (num % 2 == 0) {
//            System.out.println("num 是偶数");
//        } else {
//            System.out.println("num 是奇数");
//        }
//        6.判断数字正负
//        int num = 10;
//        if (num > 0) {
//            System.out.println("正数");
//        } else if (num < 0) {
//            System.out.println("负数");
//        } else {
//            System.out.println("0");
//        }
//        7.判断闰年
//        int year = 2000;
//        if (year % 100 == 0) {
//            if (year % 400 == 0) {
//                System.out.println("是闰年");
//            } else {
//                System.out.println("不是闰年");
//            }
//        } else {
//            if (year % 4 == 0) {
//                System.out.println("是闰年");
//            } else {
//                System.out.println("不是闰年");
//            }
//        }
//        8.switch-case语句判断
//        int day = 1;
//        switch(day) {
//            case 1:
//                System.out.println("星期一");
//                break;
//            case 2:
//                System.out.println("星期二");
//                break;
//            case 3:
//                System.out.println("星期三");
//                break;
//            case 4:
//                System.out.println("星期四");
//                break;
//            case 5:
//                System.out.println("星期五");
//                break;
//            case 6:
//                System.out.println("星期六");
//                break;
//            case 7:
//                System.out.println("星期日");
//                break;
//            default:
//                System.out.println("输入有误");
//                break;
//        }
//        9.打印1-10的数字
//        int num = 1;
//        while (num <= 10) {
//            System.out.println(num);
//            num++;
//        }
//        10.计算1-100的和
//        int n = 1;
//        int result = 0;
//        while (n <= 100) {
//            result += n;
//            n++;
//        }
//        System.out.println(result);
//        11.计算阶乘之和
//        int num = 1;
//        int sum = 0;
//        while (num <= 5) {
//            int factorResult = 1;
//            int tmp = 1;
//            while (tmp <= num) {
//                factorResult *= tmp;
//                tmp++;
//            }
//            sum += factorResult;
//            num++;
//        }
//        System.out.println("sum = " + sum);
//        12.测试break功能
//        int num = 100;
//        while (num <= 200) {
//            if (num % 3 == 0) {
//                System.out.println("找到了 3 的倍数, 为:" + num);
//                break;
//            }
//            num++;
//        }
//        13.测试continue功能
//        int num = 100;
//        while (num <= 200) {
//            if (num % 3 != 0) {
//                num++; // 这里的 ++ 不要忘记! 否则会死循环.
//                continue;
//            }
//            System.out.println("找到了 3 的倍数, 为:" + num);
//            num++;
//        }
//        14.测试for循环
//        int sum = 0;
//        for (int i = 1; i <= 5; i++) {
//            int tmp = 1;
//            for (int j = 1; j <= i; j++) {
//                tmp *= j;
//            }
//            sum += tmp;
//        }
//        System.out.println("sum = " + sum);
//        15.测试Scanner
//        Scanner sc = new Scanner(System.in);
//        System.out.println("请输入你的姓名：");
//        String name = sc.nextLine();
//        System.out.println("请输入你的年龄：");
//        int age = sc.nextInt();
//        System.out.println("请输入你的工资：");
//        float salary = sc.nextFloat();
//        System.out.println("你的信息如下：");
//        System.out.println("姓名: "+name+"\n"+"年龄："+age+"\n"+"工资："+salary);
//        sc.close();
//        16.猜数字
//        Random random = new Random();
//        Scanner sc = new Scanner(System.in);
//        int toGuess = random.nextInt(100);
//        while (true) {
//            System.out.println("请输入要输入的数字: (1-100)");
//            int num = sc.nextInt();
//            if (num < toGuess) {
//                System.out.println("低了");
//            } else if (num > toGuess) {
//                System.out.println("高了");
//            } else {
//                System.out.println("猜对了");
//                break;
//            }
//        }
//        sc.close();
//        17.多次调用方法
//        int a = 10;
//        int b = 20;
//        System.out.println("第一次调用方法之前");
//        int ret = add(a, b);
//        System.out.println("第一次调用方法之后");
//        System.out.println("ret = " + ret);
//        System.out.println("第二次调用方法之前");
//        ret = add(30, 50);
//        System.out.println("第二次调用方法之后");
//        System.out.println("ret = " + ret);
//        18.计算阶乘和方法
//        int sum = 0;
//        for (int i = 1; i <= 5; i++) {
//            sum += fac(i);
//        }
//        System.out.println("sum = " + sum);
//        19.行参与实参
//        int a = 10;
//        int b = 20;
//        swap(a, b);
//        System.out.println("main: a = " + a + " b = " + b);
//        20.方法重载测试
        System.out.println(add(1, 2));
        System.out.println(add(1.5, 2.5));
        System.out.println(add(1.5, 2.5, 3.5));
    }
//    public static int add(int x, int y) {
//        System.out.println("调用方法中 x = " + x + " y = " + y);
//        return x + y;
//    }
//public static int fac(int n) {
//    System.out.println("计算 n 的阶乘中n! = " + n);
//    int result = 1;
//    for (int i = 1; i <= n; i++) {
//        result *= i;
//    }
//    return result;
//}
//    public static void swap(int x, int y) {
//    int tmp = x;
//    x = y;
//    y = tmp;
//    System.out.println("swap: x = " + x + " y = " + y);
//}
    public static int add(int x, int y) {
        return x + y;
    }
    public static double add(double x, double y) {
        return x + y;
    }
    public static double add(double x, double y, double z) {
        return x + y + z;
    }
}