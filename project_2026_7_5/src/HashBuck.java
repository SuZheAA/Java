public class HashBuck {
    static class Node{
        public int val;
        public int key;
        public Node next;

        public Node(int key, int val){
            this.val = val;
            this.key = key;
        }
    }

    public Node[] array = new Node[10];
    public int usedSize;

    public static final double DEFAULT_LOAD_FACTOR = 0.75f;

    public void push(int key, int val){
        int index = Math.floorMod(key, array.length); // key 可能为负，% 会得到负下标
        Node cur = array[index];
        while(cur != null){
            if(cur.key == key){
                cur.val = val;
                return;
            }
            cur = cur.next;
        }
        Node node = new Node(key, val);
        node.next = array[index];
        array[index] = node;
        usedSize++;
        if(doLoadFactor() >= DEFAULT_LOAD_FACTOR){
            resize();
        }
    }

    private void resize(){
        Node[] newArray = new Node[array.length * 2];
        for(int i = 0; i < array.length; i++){
            Node cur = array[i];
            while(cur != null){
                int newIndex = Math.floorMod(cur.key, newArray.length);
                Node curN = cur.next;
                cur.next = newArray[newIndex];
                newArray[newIndex] = cur;
                cur = curN;
            }
        }
        array = newArray;
    }

    private double doLoadFactor(){
        return usedSize * 1.0 / array.length;
    }

    public int getVal(int key){
        int index = Math.floorMod(key, array.length); // key 可能为负，% 会得到负下标
        Node cur = array[index];
        while(cur != null){
            if(cur.key == key){
                return cur.val;
            }
            cur = cur.next;
        }
        return -1;
    }
}
