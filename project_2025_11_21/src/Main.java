import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
//        1.访问数组元素
//        int[] array = new int[]{10,20,30,40,50};
//        System.out.println(array[0]);
//        System.out.println(array[1]);
//        System.out.println(array[2]);
//        System.out.println(array[3]);
//        System.out.println(array[4]);
//        2.循环遍历数组
//        int[]array = new int[]{10, 20, 30, 40, 50};
//        for(int i = 0; i < array.length; i++){
//            System.out.println(array[i]);
//        }
//        3.for-each遍历数组
//        int[] array = {1, 2, 3};
//        for (int x : array) {
//            System.out.println(x);
//        }
//        4.调用方法遍历数组
//        int[]array = new int[]{10, 20, 30, 40, 50};
//        String ret = Arrays.toString(array);
//        System.out.println(ret);
//        5.数组直接作为参数传入
//        int[] array = new int[]{1,2,3,4,5};
//        int[] tmp = func1(array);
//        System.out.println(Arrays.toString(array));
//        System.out.println(Arrays.toString(tmp));
//        6.原数组基础上修改
//        int[] array = new int[]{1,2,3,4,5};
//        System.out.println(Arrays.toString(array));
//        func2(array);
//        System.out.println(Arrays.toString(array));
//        7.测试my_ToString函数
//        int[] array = new int[]{1,2,3,4,5};
//        System.out.println(my_ToString(array));
//        8.求平均值
//        int[] arr = {1,2,3,4,5,6};
//        System.out.println(avg(arr));
//        9.测试顺序查找
//        int[] arr = {1,2,3,10,5,6};
//        System.out.println(find(arr, 10));
//        10.测试二分查找
//        int[] arr = {1,2,3,4,5,6};
//        System.out.println(binarySearch(arr, 6));
//        11.测试冒泡排序
//        int[] arr = {9, 5, 2, 7};
//        bubbleSort(arr);
//        System.out.println(Arrays.toString(arr));
//        12.内置排序方法测试
//        int[] arr = {9, 5, 2, 7};
//        Arrays.sort(arr);
//        System.out.println(Arrays.toString(arr));
//        13.数组修改
//        int[] arr = {1,2,3,4,5,6};
//        int[] newArr = arr;
//        newArr[0] = 10;
//        System.out.println("newArr: " + Arrays.toString(arr));
//        14.数组拷贝方法
//        arr[0] = 1;
//        newArr = Arrays.copyOf(arr, arr.length);
//        System.out.println("newArr: " + Arrays.toString(newArr));
//        arr[0] = 10;
//        System.out.println("arr: " + Arrays.toString(arr));
//        System.out.println("newArr: " + Arrays.toString(newArr));
//        15.拷贝指定范围
//        int[] newArr2 = Arrays.copyOfRange(arr, 2, 4);
//        System.out.println("newArr2: " + Arrays.toString(newArr2));
//        16.二维数组
        int[][] arr = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                System.out.printf("%d\t", arr[row][col]);
            }
            System.out.println("");
        }
    }
//    public static int[] func1(int[] array){
//        int[] ret = new int[array.length];
//        for(int i = 0; i < array.length; i++){
//            ret[i] = array[i] * 2;
//        }
//        return ret;
//    }
//    public static void func2(int[] array){
//        for(int i = 0; i < array.length; i++){
//            array[i] = array[i] * 2;
//        }
//    }
//    public static String my_ToString(int[] array){
//        String tmp = "[";
//        for(int i = 0; i < array.length; i++){
//            if(i == array.length-1){
//                tmp += (array[i] + "]");
//            }else{
//                tmp += (array[i] + ", ");
//            }
//        }
//        return tmp;
//    }
//public static double avg(int[] arr) {
//    int sum = 0;
//    for (int x : arr) {
//        sum += x;
//    }
//    return (double)sum / (double)arr.length;
//}
//public static int find(int[] arr, int data) {
//    for (int i = 0; i < arr.length; i++) {
//        if (arr[i] == data) {
//            return i;
//        }
//    }
//    return -1;
//}
//public static int binarySearch(int[] arr, int toFind) {
//    int left = 0;
//    int right = arr.length - 1;
//    while (left <= right) {
//        int mid = (left + right) / 2;
//        if (toFind < arr[mid]) {
//            right = mid - 1;
//        } else if (toFind > arr[mid]) {
//            left = mid + 1;
//        } else {
//            return mid;
//        }
//    }
//    return -1;
//    }
//public static void bubbleSort(int[] arr) {
//    for (int i = 0; i < arr.length; i++) {
//        for (int j = 1; j < arr.length-i; j++) {
//            if (arr[j-1] > arr[j]) {
//                int tmp = arr[j - 1];
//                arr[j - 1] = arr[j];
//                arr[j] = tmp;
//            }
//        }
//    }
//}
}