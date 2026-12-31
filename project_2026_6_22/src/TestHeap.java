import java.util.Arrays;

public class TestHeap {
    public int[] elem;
    public int usedSize;

    public TestHeap(){
        this.elem=new int[10];
    }

    public void initElem(int[] array){
        if(array.length > this.elem.length){
            this.elem = new int[array.length];
        }
        this.usedSize = 0;
        for(int i = 0; i < array.length; i++){
            this.elem[i] = array[i];
            this.usedSize++;
        }
    }
    public void createHeap(){
        for(int parent = (this.usedSize - 1 - 1) / 2; parent >= 0; parent--){
            siftdown(parent, this.usedSize);
        }
    }

    /**
     *
     * @param parent 每棵子树调整时候的起始位置
     * @param usedSize 判断每棵子树何时调整结束
     */
    private void siftdown(int parent, int usedSize) {
        int child = 2 * parent + 1;
        while(child < usedSize){
            if(child + 1 < usedSize&& elem[child] < elem[child + 1]){
                child++;
            }
            if(elem[child] > elem[parent]){
                int tmp = elem[child];
                elem[child] = elem[parent];
                elem[parent] = tmp;
                parent = child;
                child = 2 * parent + 1;
            }else{
                break;
            }
        }
    }

    public void push(int val){
        if(isFull()){
            elem = Arrays.copyOf(elem, elem.length * 2);
        }
        elem[usedSize] = val;
        siftUp(usedSize);
        usedSize++;
    }

    private void siftUp(int child) {
        int parent = (child - 1) / 2;
        while(parent >= 0){
            if(elem[child] > elem[parent]){
                int tmp = elem[child];
                elem[child] = elem[parent];
                elem[parent] = tmp;
                child = parent;
                parent = (child - 1) / 2;
            }else{
                break;
            }
        }
    }

    public boolean isFull(){
        return usedSize == elem.length;
    }

    public int poll(){
        if(isEmpty()){
            return -1;
        }
        int tmp = elem[0];
        elem[0] = elem[usedSize-1];
        elem[usedSize-1] = tmp;
        siftdown(0, usedSize - 1);
        usedSize--;
        return tmp;
    }

    public boolean isEmpty(){
        return usedSize == 0;
    }

    public void heapSort(){
        int end = usedSize - 1;
        while(end > 0){
            int temp = elem[end];
            elem[end] = elem[0];
            elem[0] = temp;
            siftdown(0,end);
            end--;
        }
    }
}
