package linkedList.lrucache146;

import java.util.HashMap;

public class LRUCache {

    private class Node{
        int key;
        int val;
        Node prev;
        Node next;

        Node(int key, int val)
        {
            this.key = key;
            this.val = val;
            this.next = null;
            this.prev = null;
        }
    }

    private HashMap<Integer, Node> map = new HashMap<>();
    private Node head;
    private Node tail;
    private int capacity;

    public LRUCache(int capacity) {

        this.capacity = capacity;
        map = new HashMap<>();

        head = new Node(-1,-1);
        tail = new Node(-1,-1);

        head.next= tail;
        tail.prev = head;
    }

    private void insert(Node node)
    {
        node.next = head.next;
        node.prev  = head;

        head.next.prev = node;
        head.next = node;
    }

    private void remove(Node node)
    {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }


    public int get(int key) {

        if(!map.containsKey(key)) return -1;
        Node node = map.get(key);
        remove(node);
        insert(node);

        return node.val;
    }

    public void put(int key, int value) {

        if(map.containsKey(key))
        {
            Node node = map.get(key);
            node.val = value;

            remove(node);
            insert(node);
        }
        else{
            if(map.size() == capacity) {
                Node lru = tail.prev;
                map.remove(lru.key);
            }

            Node node = new Node(key,value);
            map.put(key,node);
            insert(node);
        }

    }
}
