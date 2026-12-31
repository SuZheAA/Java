//class Student{
//    private String name;
//    private int age;
//
//    public Student(String name,int age){
//        this.name=name;
//        this.age=age;
//    }
//
//    @Override
//    public String toString() {
//        return "Student{" +
//                "name='" + name + '\'' +
//                ", age=" + age +
//                '}';
//    }
//}
public class Main {
    public static void main(String[] args) {
//        1.创建字符串方式
//        String str = "123";
//        String str2 = new String("456");
//        char[] c = new char[]{'a', 'b', 'c'};
//        String str3 = new String(c);
//        System.out.println(str);
//        System.out.println(str2);
//        System.out.println(str3);
//        2.String本质浅析
//        String s1 = "hello";
//        String s2 = "world";
//        String s3 = s1;
//        System.out.println(s1 == s2);
//        System.out.println(s1 == s3);
//        System.out.println(s2 == s3);
//        System.out.println("====================");
//        System.out.println(s1.equals(s2));
//        System.out.println(s1.equals(s3));
//        System.out.println(s2.equals(s3));
//        3.String类的比较
//        String s1 = new String("abc");
//        String s2 = new String("ac");
//        String s3 = new String("abc");
//        String s4 = new String("abcdef");
//        System.out.println(s1.compareTo(s2));
//        System.out.println(s1.compareTo(s3));
//        System.out.println(s1.compareTo(s4));
//        String s1 = new String("abc");
//        String s2 = new String("ac");
//        String s3 = new String("ABc");
//        String s4 = new String("abcdef");
//        System.out.println(s1.compareToIgnoreCase(s2));
//        System.out.println(s1.compareToIgnoreCase(s3));
//        System.out.println(s1.compareToIgnoreCase(s4));
//        4.String类的查找
//        String s = "hello world";
//        for(int i = 0; i < s.length(); i++) {
//            System.out.println(s.charAt(i));
//        }
//        int index = s.indexOf('l');
//        System.out.println(index);
//        index = s.indexOf('l', 3);
//        System.out.println(index);
//        int index = s.indexOf("ll");
//        System.out.println(index);
//        index = s.indexOf("ll", 5);
//        System.out.println(index);
//        int index = s.lastIndexOf('l');
//        System.out.println(index);
//        index = s.lastIndexOf('l', 5);
//        System.out.println(index);
//        index = s.lastIndexOf("ll");
//        System.out.println(index);
//        index = s.lastIndexOf("ll", 1);
//        System.out.println(index);
//        5.字符串的转化
//        String s1 = String.valueOf(1234);
//        String s2 = String.valueOf(12.34);
//        String s3 = String.valueOf(true);
//        String s4 = String.valueOf(new Student("suzhe",20));
//        System.out.println(s1);
//        System.out.println(s2);
//        System.out.println(s3);
//        System.out.println(s4);
//        int data1 = Integer.parseInt("1234");
//        double data2 = Double.parseDouble("1234.56");
//        System.out.println(data1 + 1);
//        System.out.println(data2 + 0.1);
//        String s1 = "hello";
//        String s2 = "WORLD";
//        System.out.println(s1.toUpperCase());
//        System.out.println(s2.toLowerCase());
//        String s = "hello";
//        char[] arr = s.toCharArray();
//        for(int i = 0; i < arr.length; i++){
//            System.out.println(arr[i]);
//        }
//        String s = String.format("%d-%d-%d",2025,12,23);
//        System.out.println(s);
//        6.字符串的替换
//        String s = "hello world";
//        String tmp = s.replace('l', 'a');
//        String tmp = s.replace("ll","aaaaaa");
//        System.out.println(tmp);
//        String s = "aababcabcdabcde";
//        String tmp = s.replaceFirst("ab", "uuu");
//        System.out.println(tmp);
//        tmp = s.replaceAll("ab", "uuu");
//        System.out.println(tmp);
//        7.字符串的拆分
//        String s = "name=zhangsan&age=10";
//        String[] strings = s.split("&");
//        for(int i = 0; i < strings.length; i++) {
//            String[] ss =  strings[i].split("=");
//            for(int j = 0; j < ss.length; j++) {
//                System.out.println(ss[j]);
//            }
//            System.out.println();
//        }
//        String[] strings = s.split("&|=");
//        for(int i = 0; i < strings.length; i++) {
//            System.out.println(strings[i]);
//        }
//        String s = "hello world hello bit hello suzhe";
//        String[] ret1 = s.split(" ");
//        String[] ret2 = s.split(" ", 3);
//        for(int i = 0; i < ret1.length; i++){
//            System.out.println(ret1[i]);
//        }
//        System.out.println("============");
//        for(int i = 0; i < ret2.length; i++){
//            System.out.println(ret2[i]);
//        }
//        String ip = "192.168.100.245";
//        String[] s1 = ip.split(".");
//        String[] s2 = ip.split("\\.");
//        for (int i = 0; i < s1.length; i++) {
//            System.out.println(s1[i]);
//        }
//        System.out.println("============");
//        for (int i = 0; i < s2.length; i++) {
//            System.out.println(s2[i]);
//        }
//        8.字符串的截取
//        String s = "abcdefghijklmn";
//        String ret1 = s.substring(4);
//        String ret2 = s.substring(4, 8);
//        System.out.println(ret1);
//        System.out.println(ret2);
//        String s = "    hello world    ";
//        System.out.println(s.trim());
//        9.字符串的修改
//        String s = "hello";
//        s += " world";
//        System.out.println(s);
//        StringBuilder temp = new StringBuilder();
//        temp.append("hello");
//        temp.append(" world");
//        String s = temp.toString();
//        long start = System.currentTimeMillis();
//        String s = "";
//        for(int i = 0; i < 10000; ++i){
//            s += i;
//        }
//        long end = System.currentTimeMillis();
//        System.out.println(end - start);
//
//        start = System.currentTimeMillis();
//        StringBuffer sbf = new StringBuffer("");
//        for(int i = 0; i < 10000; ++i){
//            sbf.append(i);
//        }
//        end = System.currentTimeMillis();
//        System.out.println(end - start);
//
//        start = System.currentTimeMillis();
//        StringBuilder sbd = new StringBuilder();
//        for(int i = 0; i < 10000; ++i){
//            sbd.append(i);
//        }
//        end = System.currentTimeMillis();
//        System.out.println(end - start);
//        10.StringBuilder方法应用
        StringBuilder sb1 = new StringBuilder("hello");
        StringBuilder sb2 = sb1;
        sb1.append(' '); // hello
        sb1.append("world"); // hello world
        sb1.append(123); // hello world123
        System.out.println(sb1); // hello world123
        System.out.println(sb1 == sb2); // true
        System.out.println(sb1.charAt(0)); // 获取0号位上的字符 h
        System.out.println(sb1.length()); // 获取字符串的有效长度14
        System.out.println(sb1.capacity()); // 获取底层数组的总大小
        sb1.setCharAt(0, 'H'); // 设置任意位置的字符 Hello world123
        sb1.insert(0, "Hello world!!!"); // Hello world!!!Hello world123
        System.out.println(sb1);
        System.out.println(sb1.indexOf("Hello")); // 获取Hello第一次出现的位置
        System.out.println(sb1.lastIndexOf("hello")); // 获取hello最后一次出现的位置
        sb1.deleteCharAt(0); // 删除首字符
        sb1.delete(0,5); // 删除[0, 5)范围内的字符
        String str = sb1.substring(0, 5); // 截取[0, 5)区间中的字符以String的方式返回
        System.out.println(str);
        sb1.reverse(); // 字符串逆转
        str = sb1.toString(); // 将StringBuffer以String的方式返回
        System.out.println(str);
    }
}