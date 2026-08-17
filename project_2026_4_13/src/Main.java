public class Main {
    public static void main(String[] args) {
//        1.正常switch-case结构
//        String data = "one";
//        int result;
//        switch(data) {
//            case "one":
//                result =  1;
//                break;
//            case "two":
//                result =  2;
//                break;
//            default:
//                result =  -1;
//                break;
//        }
//        System.out.println(result);
//        2.简化后的switch-case结构
//        String data = "one" ;
//        int result = switch (data) {
//            case "one"->1;
//            case "two"->2;
//            default->-1;
//        };
//        System.out.println(result) ;
//        3.yield关键字替换
        String data = "one" ;
        int result = switch (data) {
            case "one" : yield 1;
            case "two": yield 2;
            default : yield -1;
        };
        System.out.println(result) ;
    }
}