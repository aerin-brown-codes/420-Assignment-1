package ca.mcgill.ecse420.a3.Q2;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FineGrainedSet<T> {
    private Node<T> head;

    public FineGrainedSet() {
        // set up head
        this.head = new Node<T>(null, Integer.MIN_VALUE);
        Node<T> tail = new Node<T>(null, Integer.MAX_VALUE);
        this.head.next = tail;
    }

    public boolean add(T value) {
        // from textbook and class
        int key = value.hashCode();
        this.head.lock.lock();
        Node<T> predecessor = head;
        try {
            Node<T> current = predecessor.next;
            current.lock.lock();
            try {
                while (current.key < key) {
                    predecessor.lock.unlock();
                    predecessor = current;
                    current = current.next;
                    current.lock.lock();
                }
                if (current.key == key) {
                    return false;
                }
                Node<T> newNode = new Node<T>(value, key);
                newNode.next = current;
                predecessor.next = newNode;
                return true;
            } finally {
                current.lock.unlock();
            }
        }
        finally {
            predecessor.lock.unlock();
        }
    }

    public boolean remove(T value) {
        // from textbook and class
        Node<T> predecessor = this.head;
        predecessor.lock.lock();
        int key = value.hashCode();
        try {
            Node<T> current = predecessor.next;
            current.lock.lock();
            try {
                while (current.key < key) {
                    predecessor.lock.unlock();
                    predecessor = current;
                    current = current.next;
                    current.lock.lock();
                }
                if (current.key == key) {
                    predecessor.next = current.next;
                    return true;
                }
                return false;
            } finally {
                current.lock.unlock();
            }
        } finally {
            predecessor.lock.unlock();
        }
    }

    public boolean contains(T value) {
        int key = value.hashCode(); // search key
        // Hand over hand locking
        Node<T> predecessor = this.head;
        predecessor.lock.lock();
        try {
            Node<T> current = predecessor.next;
            current.lock.lock();
            try {
                while (current.key < key) {
                    predecessor.lock.unlock();
                    predecessor = current;
                    current = current.next;
                    current.lock.lock();
                }
                return current.key == key; // true if we found the key
                //false if current key > key and thus the item isn't present
            } finally {
                current.lock.unlock();
            }
        } finally {
            predecessor.lock.unlock();
        }
    }

    public class Node<T> {
        private T value;
        private int key;
        private Lock lock;
        public Node<T> next = null;

        public Node(T value, int key) {
            this.value = value;
            this.key = key;
            this.lock = new ReentrantLock();
        }
    }
}
