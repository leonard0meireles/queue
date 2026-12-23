package model.util;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;
import java.util.NoSuchElementException;


/**
 * Queue implemented by the {@code author} to study and understand Data
 * Structures.
 * 
 * @param <T> the type of the elements
 * @author Leonardo
 * @since 12-20-2026
 */
public class Queue<T> {

    private List<T> list;

    public Queue(){
        this.list = new ArrayList<T>();
    }

    /**
     * To add the {@code item} on the Queue.
     * 
     * @param item to be in queue
     */
    public void add(T item){
        this.getList().add(item);
    }
    /**
     * Dequeue the first item from the Queue, otherwise, the item at the {@code start}
     * and return it. Throws {@code EmptyStackException} if queue is empty.
     * 
     * @return T item dequeued from the {@code start}
     * @throws EmptyStackException if the queue is empty
     */
    public T remove(){
        if(this.isEmpty()){
            throw new NoSuchElementException();
        }
        return this.getList().removeFirst();
    }

    /**
     * Returns the first element of the queue, otherwise, at the {@code start} of the
     * queue without dequeuing it. Throws {@code EmptyStackException} if queue is
     * empty.
     * 
     * @return T item at the {@code start}
     * @throws EmptyStackException if the queue is empty
     */
    public T peek(){
        if(this.isEmpty()){
            throw new NoSuchElementException();
        }
        return this.getList().getFirst();
    }
    
    /**
     * Returns the number of {@code items} does the queue contains.
     * 
     * @return the number of {@code items} does the queue contains
     */
    public int count(){
        return this.getList().size();
    }

    /**
     * Returns if the queue is empty.
     * 
     * @return if the queue is empty
     */
    public boolean isEmpty(){
        return (this.getList().size() == 0);
    }

    private List<T> getList() {
        return list;
    }

    private void setList(List<T> list) {
        this.list = list;
    }

    
    
}
