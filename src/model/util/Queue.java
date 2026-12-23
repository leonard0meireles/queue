package model.util;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Queue<T> {

    private List<T> list;

    public Queue(){
        this.list = new ArrayList<T>();
    }

    public void add(T item){
        this.getList().add(item);
    }

    public T remove(){
        if(this.isEmpty()){
            throw new NoSuchElementException();
        }
        return this.getList().removeFirst();
    }

    public T peek(){
        if(this.isEmpty()){
            throw new NoSuchElementException();
        }
        return this.getList().getFirst();
    }
    
    public int count(){
        return this.getList().size();
    }

    public boolean isEmpty(){
        return (this.getList().size() == 0);
    }

    public List<T> getList() {
        return list;
    }

    private void setList(List<T> list) {
        this.list = list;
    }

    
    
}
