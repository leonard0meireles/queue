package model.util;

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

    private DoublyLinkedList<T> list;

    public Queue(){
        this.list = new DoublyLinkedList<T>();
    }

    /**
     * To add the {@code item} on the Queue.
     * 
     * @param item to be in queue
     */
    public void add(T item){
        this.list.addAtEnd(item);
    }
    /**
     * Dequeue the first item from the Queue, otherwise, the item at the {@code start}
     * and return it. Throws {@code NoSuchElementException} if queue is empty.
     * 
     * @return T item dequeued from the {@code start}
     * @throws NoSuchElementException if the queue is empty
     */
    public T remove(){
        if(this.isEmpty()){
            throw new NoSuchElementException("The queue is empty");
        }
        return this.list.removeHead();
    }

    /**
     * Returns the first element of the queue, otherwise, at the {@code start} of the
     * queue without dequeuing it. Throws {@code NoSuchElementException} if queue is
     * empty.
     * 
     * @return T item at the {@code start}
     * @throws NoSuchElementException if the queue is empty
     */
    public T peek(){
        if(this.isEmpty()){
            throw new NoSuchElementException("The queue is empty");
        }
        return this.list.get(0);
    }
    
    /**
     * Returns the number of {@code items} does the queue contains.
     * 
     * @return the number of {@code items} does the queue contains
     */
    public int count(){
        return this.list.getSize();
    }

    /**
     * Returns if the queue is empty.
     * 
     * @return if the queue is empty
     */
    public boolean isEmpty(){
        return (this.list.getSize() == 0);
    }
    
}
