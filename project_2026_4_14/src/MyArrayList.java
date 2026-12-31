import java.util.Arrays;

public class MyArrayList implements IList {
    public int[] array;
    public int usedSize;

    public static final int DEFAULT_CAPACITY = 10;

    @Override
    public boolean isFull() {
        return this.usedSize == array.length;
    }

    private void grow(){
        this.array = Arrays.copyOf(this.array, this.array.length * 2);
    }

    @Override
    public void add(int data) {
        if(isFull()){
            grow();
        }
        this.array[this.usedSize++] = data;
    }

    private boolean checkPos(int pos){
        return pos >= 0 && pos <= this.usedSize;
    }

    @Override
    public void add(int pos, int data) {
        if(isFull()){
            grow();
        }
        if(checkPos(pos)){
            for(int i = this.usedSize - 1; i >= pos; i--){
                this.array[i + 1] = this.array[i];
            }
            this.array[pos] = data;
            this.usedSize++;
        }
    }

    @Override
    public boolean contains(int toFind) {
        for(int i = 0; i < this.usedSize; i++){
            if(this.array[i] == toFind){
                return true;
            }
        }
        return false;
    }

    @Override
    public int indexOf(int toFind) {
        for(int i = 0; i < this.usedSize; i++){
            if(this.array[i] == toFind){
                return i;
            }
        }
        return -1;
    }

    private boolean checkPos2(int pos){
        return pos >= 0 && pos < this.usedSize;
    }

    public boolean isEmpty() {
        return this.usedSize == 0;
    }

    @Override
    public int get(int pos) {
        if(isEmpty()){
            return -1;
        }
        if(checkPos2(pos)){
            return this.array[pos];
        }
        return -1;
    }

    @Override
    public void set(int pos, int value) {
        if(!checkPos2(pos)){
            System.out.println("ERROR");
            return;
        }
        array[pos] = value;
    }

    @Override
    public void remove(int toRemove) {
        if(!isEmpty()){
            int pos = indexOf(toRemove);
            if(pos != -1){
                for(int i = pos; i < this.usedSize - 1; i++){
                    array[i] = array[i + 1];
                }
                this.usedSize--;
            }
        }
    }

    @Override
    public int size() {
        return this.usedSize;
    }

    @Override
    public void clear() {
        this.usedSize = 0;
    }

    @Override
    public void display() {
        for(int i = 0; i < this.usedSize; i++) {
            System.out.print(array[i] + " ");
        }
    }

    public MyArrayList() {
        this.array = new int[DEFAULT_CAPACITY];
    }
}
