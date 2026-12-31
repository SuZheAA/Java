import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class Sort {
    public static void insertSort(int[] array){
        for(int i = 1; i < array.length; i++){
            int temp = array[i];
            int j = i - 1;
            for(; j >= 0; j--){
                if(array[j] > temp){
                    array[j + 1] = array[j];
                }else{
                    array[j + 1] = temp;
                    break;
                }
            }
            array[j + 1] = temp;
        }
    }

    public static void shellSort(int[] array){
        int gap = array.length;
        while(gap > 1){
            gap /= 2;
            shell(array, gap);
        }
    }

    private static void shell(int[] array, int gap) {
        for(int i = gap; i < array.length; i++){
            int temp = array[i];
            int j = i - gap;
            for(; j >= 0; j -= gap){
                if(array[j] > temp){
                    array[j + gap] = array[j];
                }else{
                    array[j + gap] = temp;
                    break;
                }
            }
            array[j + gap] = temp;
        }
    }

    public static void selectSort(int[] array){
//        for(int i = 0; i < array.length; i++){
//            int minIndex = i;
//            for(int j = i + 1; j < array.length; j++){
//                if(array[j] < array[minIndex]){
//                    minIndex = j;
//                }
//            }
//            swap(array, i, minIndex);
//        }
        int left = 0;
        int right = array.length - 1;
        while(left < right){
            int minIndex = left;
            int maxIndex = left;
            for(int i = left + 1; i <= right; i++){
                if(array[i] < array[minIndex]){
                    minIndex = i;
                }
                if(array[i] > array[maxIndex]){
                    maxIndex = i;
                }
            }
            swap(array, left, minIndex);
            if(maxIndex == left){
                maxIndex = minIndex;
            }
            swap(array, right, maxIndex);
            left++;
            right--;
        }
    }

    private static void swap(int[] array, int index1, int index2){
        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }


    public static void heapSort(int[] array) {
        createHeap(array);
        int end = array.length - 1;
        while(end > 0){
            swap(array, 0, end);
            siftDown(array, 0, end);
            end--;
        }
    }

    private static void createHeap(int[] array){
        for(int parent = array.length / 2 - 1; parent >= 0; parent--){
            siftDown(array, parent, array.length);
        }
    }

    /**
     *
     * @param array
     * @param parent 每棵子树调整时候的根节点
     * @param length 每棵子树调整时候的结束节点
     */
    private static void siftDown(int[] array, int parent, int length){
        int child = parent * 2 + 1;
        while(child < length){
            if(child + 1 < length && array[child] < array[child + 1]){
                child++;
            }
            if(array[child] > array[parent]){
                swap(array, child, parent);
                parent = child;
                child = parent * 2 + 1;
            }else{
                break;
            }
        }
    }

    public static void bubbleSort(int[] array){
        for(int i = 0; i < array.length; i++){
            boolean flag = false;
            for(int j = 0; j < array.length - i - 1; j++){
                if(array[j] > array[j + 1]){
                    swap(array, j, j + 1);
                    flag = true;
                }
            }
            if(!flag){
                break;
            }
        }
    }

    public static void quickSort(int[] array){
        //quick(array, 0, array.length - 1);
        quickNor(array, 0, array.length - 1);
    }

    public static void quickNor(int[] array, int start, int end){
        if(start >= end){
            return;
        }

        Deque<Integer> stack = new ArrayDeque<>();
        int pivot = partitionHole(array, start, end);
        if(pivot > start + 1){
            stack.push(start);
            stack.push(pivot - 1);
        }
        if(pivot < end - 1){
            stack.push(pivot + 1);
            stack.push(end);
        }
        while(!stack.isEmpty()){
            end = stack.pop();
            start = stack.pop();
            pivot = partitionHole(array, start, end);
            if(pivot > start + 1){
                stack.push(start);
                stack.push(pivot - 1);
            }
            if(pivot < end - 1){
                stack.push(pivot + 1);
                stack.push(end);
            }
        }
    }

    private static void quick(int[] array, int start, int end){
        if(start >= end){
            return;
        }

        if(end - start + 1 <= 10){
            insertSortRange(array,  start, end);
            return;
        }

        int midIndex = getMiddleNum(array, start, end);
        swap(array, start, midIndex);

        //int pivot = partitionHoare(array, start, end);
        int pivot = partitionHole(array, start, end);

        quick(array, start, pivot - 1);
        quick(array, pivot + 1, end);
    }

    private static void insertSortRange(int[] array,  int start, int end){
        for(int i = start + 1; i <= end; i++){
            int temp = array[i];
            int j = i - 1;
            for(; j >= start; j--){
                if(array[j] > temp){
                    array[j + 1] = array[j];
                }else{
                    array[j + 1] = temp;
                    break;
                }
            }
            array[j + 1] = temp;
        }
    }

    private static int partitionHoare(int[] array, int left, int right){
        int tmp = array[left];
        int tmpLeft = left;
        while(left < right){
            while(left < right && array[right] >= tmp){
                right--;
            }

            while(left < right && array[left] <= tmp){
                left++;
            }

            swap(array, left, right);
        }

        swap(array, left, tmpLeft);
        return left;
    }

    private static int partitionHole(int[] array, int left, int right){
        int tmp = array[left];
        while(left < right){
            while(left < right && array[right] >= tmp){
                right--;
            }

            array[left] = array[right];

            while(left < right && array[left] <= tmp){
                left++;
            }

            array[right] = array[left];
        }

        array[left] = tmp;
        return left;
    }

    private static int partition2Ptr1(int[] array, int left, int right) {
        int prev = left ;
        int cur = left+1;
        while (cur <= right) {
            if(array[cur] < array[left] && array[++prev] != array[cur]) {
                swap(array,cur,prev);
            }
            cur++;
        }
        swap(array,prev,left);
        return prev;
    }

    private static int partition2Ptr2(int[] array, int left, int right) {
        int d = left + 1;
        int pivot = array[left];
        for (int i = left + 1; i <= right; i++) {
            if (array[i] < pivot) {
                swap(array, i, d);
                d++;
            }
        }
        swap(array, d - 1, left);
        return d - 1;
    }

    private static int getMiddleNum(int[] array, int left, int right) {
        int mid = (left + right) / 2;
        if (array[left] < array[mid]) {
            if (array[mid] < array[right]) {
                return mid;
            } else if (array[left] > array[right]) {
                return left;
            } else {
                return right;
            }
        } else {
            if (array[mid] > array[right]) {
                return mid;
            } else if (array[left] < array[right]) {
                return left;
            } else {
                return right;
            }
        }
    }

    public static void mergeSort(int[] array) {
        mergeSortTmp(array, 0, array.length - 1);
    }

    private static void mergeSortTmp(int[] array, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = (left + right) / 2;
        mergeSortTmp(array, left, mid);
        mergeSortTmp(array, mid + 1, right);

        merge(array, left, mid, right);
    }

    private static void merge(int[] array, int left, int mid, int right) {
        int[] tmp = new int[right - left + 1];
        int k = 0;
        int s1 = left;
        int e1 = mid;
        int e2 = right;
        int s2 = mid + 1;
        while(s1 <= e1 && s2 <= e2) {
            if(array[s1] <= array[s2]) {
                tmp[k++] = array[s1++];
            }else{
                tmp[k++] = array[s2++];
            }
        }
        while(s1 <= e1) {
            tmp[k++] = array[s1++];
        }
        while(s2 <= e2) {
            tmp[k++] = array[s2++];
        }
        for(int i = 0; i < k; i++){
            array[left + i] = tmp[i];
        }
    }

    public static void mergeSortNor(int[] array) {
        int gap = 1;
        while(gap < array.length){

            for(int i = 0; i < array.length; i = i + gap * 2){
                int left = i;
                int mid = left + gap - 1;
                if(mid >= array.length){
                    mid = array.length - 1;
                }
                int right = mid + gap;
                if(right >= array.length){
                    right = array.length - 1;
                }
                merge(array, left, mid, right);
            }

            gap *= 2;
        }
    }

    public static void countSort(int[] array) {
        if(array.length == 0){
            return;
        }
        int maxVal = array[0];
        int minVal = array[0];
        for(int i = 1; i < array.length; i++){
            if(array[i] > maxVal){
                maxVal = array[i];
            }
            if(array[i] < minVal){
                minVal = array[i];
            }
        }
        int len = maxVal - minVal + 1;
        int[] count = new int[len];
        for(int i = 0; i < array.length; i++){
            int index = array[i];
            count[index - minVal]++;
        }
        int index = 0;
        for(int i = 0; i < count.length; i++){
            while(count[i] != 0){
                array[index++] = i + minVal;
                count[i]--;
            }
        }
    }
}
