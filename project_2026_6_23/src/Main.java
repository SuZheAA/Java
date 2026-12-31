import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void orderArray(int[] array) {
        for(int i = 0; i < array.length; i++){
            array[i] = i;
        }
    }

    public static void notOrderArray(int[] array) {
        Random random = new Random();
        for(int i = 0; i < array.length; i++){
            array[i] = random.nextInt(100000);
        }
    }

    /**
     * 测试简单的数据能否执行，测试算法是否正确
     */
    public static void testSimple() {
        int[] array = {9, 2, 8, 3, 7, 1, 5, 0, 4, 6};
        System.out.println(Arrays.toString(array));
        //Sort.insertSort(array);
        //Sort.shellSort(array);
        //Sort.selectSort(array);
        //Sort.heapSort(array);
        //Sort.quickSort(array);
        Sort.mergeSort(array);
        System.out.println(Arrays.toString(array));
    }

    public static void testOther() {
        int[] array = new int[100000];
//        orderArray(array);
//        testInsert(array);
//        notOrderArray(array);
//        testInsert(array);

//        orderArray(array);
//        testShell(array);
//        notOrderArray(array);
//        testShell(array);

//        orderArray(array);
//        testSelect(array);
//        notOrderArray(array);
//        testSelect(array);

//        orderArray(array);
//        testHeap(array);
//        notOrderArray(array);
//        testHeap(array);

//        orderArray(array);
//        testQuick(array);
//        notOrderArray(array);
//        testQuick(array);
        orderArray(array);
        testMerge(array);
        notOrderArray(array);
        testMerge(array);
    }

    public static void testInsert(int[] array) {
        array = Arrays.copyOf(array, array.length);
        long startTime = System.currentTimeMillis();
        Sort.insertSort(array);
        long endTime = System.currentTimeMillis();
        System.out.println("直接插入排序耗时：" + (endTime - startTime) + "ms");
    }

    public static void testShell(int[] array) {
        array = Arrays.copyOf(array, array.length);
        long startTime = System.currentTimeMillis();
        Sort.shellSort(array);
        long endTime = System.currentTimeMillis();
        System.out.println("希尔插入排序耗时：" + (endTime - startTime) + "ms");
    }

    public static void testSelect(int[] array) {
        array = Arrays.copyOf(array, array.length);
        long startTime = System.currentTimeMillis();
        Sort.selectSort(array);
        long endTime = System.currentTimeMillis();
        System.out.println("直接选择排序耗时：" + (endTime - startTime) + "ms");
    }

    public static void testHeap(int[] array) {
        array = Arrays.copyOf(array, array.length);
        long startTime = System.currentTimeMillis();
        Sort.heapSort(array);
        long endTime = System.currentTimeMillis();
        System.out.println("堆排序耗时：" + (endTime - startTime) + "ms");
    }

    public static void testQuick(int[] array) {
        array = Arrays.copyOf(array, array.length);
        long startTime = System.currentTimeMillis();
        Sort.quickSort(array);
        long endTime = System.currentTimeMillis();
        System.out.println("快速排序耗时：" + (endTime - startTime) + "ms");
    }

    public static void testMerge(int[] array) {
        array = Arrays.copyOf(array, array.length);
        long startTime = System.currentTimeMillis();
        Sort.mergeSort(array);
        long endTime = System.currentTimeMillis();
        System.out.println("归并插入排序耗时：" + (endTime - startTime) + "ms");
    }

    public static void main(String[] args) {
        testSimple();
        testOther();
    }
}