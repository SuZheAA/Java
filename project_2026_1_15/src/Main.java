class LogIn{
    private String userName = "admin";
    private String password = "123456";

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void loginInfo(String userName, String password) throws UserNameException, PassWordException{
        if (!this.userName.equals(userName)) {
            throw new UserNameException("用户名错误异常...");
        }
        if (!this.password.equals(password)) {
            throw new PassWordException("密码错误异常...");
        }
        System.out.println("登陆成功");
    }
}
public class Main {
//    public static class Person{
//        private String name;
//        private String gender;
//        int age;
//        // 想要让该类支持深拷贝，覆写Object类的clone方法即可
//        @Override
//        public Person clone() {
//            return (Person)super.clone();
//        }
//    }
//    public static void testException(int a){
//        if(a == 0){
//            throw new ArithmeticException();
//        }
//    }
//    public static void function(int a) throws CloneNotSupportedException {
//        if(a == 10)
//            throw new CloneNotSupportedException();
//    }
//public static int getData() {
//    Scanner sc = null;
//    try {
//        sc = new Scanner(System.in);
//        int data = sc.nextInt();
//        return data;
//    } catch (InputMismatchException e) {
//        e.printStackTrace();
//    } finally {
//        System.out.println("finally中代码");
//    }
//    System.out.println("try-catch-finally之后代码");
//    if (null != sc) {
//        sc.close();
//    }
//    return 0;
//}

    public static void main(String[] args) throws CloneNotSupportedException {
//        1.算数异常
//        System.out.println(10/0);
//        2.数组越界异常
//        int[] arr = new int[]{1,2,3,4,5};
//        System.out.println(arr[10]);
//        3.空指针引用异常
//        int[] arr = null;
//        System.out.println(arr.length);
//        testException(0);
//        4.测试throws
//        Person p1 = new Person();
//        Person p2 = (Person)p1.clone();
//        try{
//            function(10);
//            System.out.println("haha");
//        }catch (CloneNotSupportedException e){
//            System.out.println("捕获异常");
//        }
//        System.out.println("程序正常执行");
//        5.若没有出现提前说明的异常
//        try {
//            int[] array = {1,2,3};
//            System.out.println(array[3]); // 此处会抛出数组越界异常
//        }catch (NullPointerException e){ // 捕获时候捕获的是空指针异常--真正的异常无法被捕获到
//            e.printStackTrace();
//        }
//        System.out.println("后序代码");
//        6.多次捕获异常
//        int[] arr = {1, 2, 3};
//        try {
//            System.out.println("before");
//            System.out.println(arr[100]);
//            System.out.println("after");
//        } catch (ArrayIndexOutOfBoundsException e) {
//            System.out.println("这是个数组下标越界异常");
//            e.printStackTrace();
//        } catch (NullPointerException e) {
//            System.out.println("这是个空指针异常");
//            e.printStackTrace();
//        }
//        System.out.println("after try catch");
//        7.父类与子类异常
//        int[] arr = {1, 2, 3};
//        try {
//            System.out.println("before");
//            arr = null;
//            System.out.println(arr[100]);
//            System.out.println("after");
//        } catch (Exception e) { // Exception可以捕获到所有异常
//            e.printStackTrace();
//        }catch (NullPointerException e){ // 永远都捕获执行到
//            e.printStackTrace();
//        }
//        System.out.println("after try catch");
//        8.finally验证
//        int data = getData();
//        System.out.println(data);
//        9.自定义异常类
        LogIn logIn = new LogIn();
        logIn.setUserName("admin");
        logIn.setPassword("123456");
        try{
            logIn.loginInfo("admin", "123");
        }catch(UserNameException e){
            e.printStackTrace();
        }catch(PassWordException e){
            e.printStackTrace();
        }
    }
}