package mm.prog2.exercises.set07;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

public class MyDeque<T> implements Iterable<T> {   //deque<t> class holds element of any type
    private Deque<T> deque;
    private int initial_capacity = 0;
    public MyDeque(int i){
        deque = new ArrayDeque<>(i);
        initial_capacity += i;
    }

    boolean isEmpty(){
        return deque.isEmpty();
    }
    /*
    boolean isFull(){
    }*/

    int size(){
        return deque.size();
    }


    int capacity(){
        return initial_capacity;
    }


    T get(int i){
        Iterator<T> iterator = deque.iterator();
        int curr = 0;
        while(iterator.hasNext()){
            T el = iterator.next();
            if(curr == i){
                return el;
            }
            curr++;
        }
    return null;
    }

    void addFirst(T elem){
        deque.add(elem);
    }

    T getFirst(){
      return deque.getFirst();
    }
    T removeFirst(){
        return deque.removeFirst();
    }
    void addLast(T elem){
        deque.addLast(elem);
    }
    T getLast(){
        return deque.getLast();
    }

    T removeLast(){
        return deque.removeLast();
    }
    @Override
    public String toString(){
        return deque.toString();
    }

@Override
    public Iterator<T> iterator() {
        Iterator<T> it = new Iterator<T>() {
            private int curr = 0;
            @Override
            public boolean hasNext() {
                return curr < deque.size() && get(curr) != null;
            }

            @Override
            public T next() {
                return get(curr++);
            }
        };
        return it;
    }


}
