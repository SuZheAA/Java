import java.util.Comparator;
import java.util.PriorityQueue;

class Intcmp implements Comparator<Integer> {
    public int compare(Integer o1, Integer o2){
        return o2.compareTo(o1);
    }
}

public class Main {
    public static void main(String[] args) {
//        int[] array = {27,15,19,18,28,34,65,49,25,37};
//        TestHeap testHeap = new TestHeap();
//        testHeap.initElem(array);
//
//        testHeap.createHeap();
//
//        testHeap.heapSort();
//
//        testHeap.push(80);
//
//        System.out.println(testHeap.poll());
//        System.out.println(testHeap.poll());

//        PriorityQueue<Integer> pq = new PriorityQueue<>();
//
//        pq.offer(10);
//        pq.offer(20);
//        pq.offer(30);
//
//        System.out.println(pq.peek());
        PriorityQueue<Integer> pq = new PriorityQueue<>(new Intcmp());

        pq.offer(10);
        pq.offer(20);
        pq.offer(30);

        System.out.println(pq.peek());
    }
}