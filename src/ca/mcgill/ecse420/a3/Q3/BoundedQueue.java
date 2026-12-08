package ca.mcgill.ecse420.a3.Q3;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BoundedQueue<T> implements Queue<T> {
    private T[] items;

    private volatile int head;
    private volatile int tail;

    private Lock enqLock = new ReentrantLock(); // head
    private Lock deqLock = new ReentrantLock(); // tail

    private Condition notFullCondition = enqLock.newCondition();
    private Condition notEmptyCondition = deqLock.newCondition();

    public BoundedQueue(int capacity){
        items = (T[]) new Object[capacity]; // double check this
        head = 0;
        tail = 0;

    }
    
    /*
    * Adds an object at the tail of the queue
    */
    public void enq(T x){
        boolean mustWakeDequeuers = false;
        enqLock.lock();
        int size = tail - head;

        try{
            while(size == items.length){
                try{
                    notFullCondition.await();
                } catch(InterruptedException e){}
            }

            items[tail % items.length] = x; // Node e = new Node(x)
            tail++; // tail.next=e; tail = tail.next;

            if (size == 1){
                mustWakeDequeuers = true;
            }
        } finally{
            enqLock.unlock();
        }

        if(mustWakeDequeuers){
            deqLock.lock();
            try{
                notEmptyCondition.signalAll();
            } finally{
                deqLock.unlock();
            }
        }
    }

    /*
    * Remove the object at the head of the queue, and returns it
    */
    public T deq(){
        T result;
        boolean mustWakeEnqueuers = false;
        int size = tail - head;
        deqLock.lock();

        try{
            while (size == 0){
                try{
                    notEmptyCondition.await();
                } catch(InterruptedException e){}
            }
            
            result = items[head % items.length];
            head++;

            if(size == items.length -1){
                mustWakeEnqueuers = true;
            }

        } finally{
            deqLock.unlock();
        }

        if(mustWakeEnqueuers){
            enqLock.lock();

            try{
                notFullCondition.signalAll();
            } finally{
                enqLock.unlock();
            }
        }

        return result;
    }
}
