package model.util;

import java.util.ArrayList;
import java.util.List;

public class Queue<T> {

    private List<T> list;

    public Queue(){
        this.list = new ArrayList<T>();
    }

    public void add(T item){
        this.getList().add(item);
    }

    public T remove(){
        return this.getList().removeFirst();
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
