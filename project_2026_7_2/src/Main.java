import java.util.*;

public class Main {

    public static void main(String[] args) {
        TreeSet<String> set = new TreeSet<>();
        set.add("abcd");
        set.add("hello");
        set.add("world");

//        System.out.println(set.contains("abcd"));
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next() + " ");
        }
    }

    public static void main_map(String[] args) {
//        BinarySearchTree bst = new BinarySearchTree();
//        bst.insert(10);
//        bst.insert(5);
//        bst.insert(15);
//        bst.insert(9);
//
//        BinarySearchTree.TreeNode ret = bst.search(15);
//        System.out.println(ret.val);
        TreeMap<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("abc", 3);
        treeMap.put("hello", 2);
        treeMap.put("world", 5);

//        Set<String> set = treeMap.keySet();
//        Collection<Integer> collection = treeMap.values();
        Set<Map.Entry<String, Integer>> entrySet = treeMap.entrySet();
        for(Map.Entry<String, Integer> entry : entrySet) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

//        int val = treeMap.get("hello");
//        int val = treeMap.get("hello2");
//        Integer val = treeMap.get("hello2");
//        Integer val = treeMap.getOrDefault("hello2", 100);
//        treeMap.remove("hello");
//        int val = treeMap.get("hello");
//        System.out.println(val);
    }
}