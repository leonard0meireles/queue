package application;

import model.util.Queue;

public class Main {
    public static void main(String[] args) {
        Queue<String> queue = new Queue<>();
        System.out.println("Is queue empty? " + queue.isEmpty());
        System.out.println("Count: " + queue.count());

        queue.add("Maria");
        queue.add("João");
        queue.add("Ana");

        System.out.println("\nIs queue empty? " + queue.isEmpty());
        System.out.println("Count: " + queue.count());
        System.out.println("Peek: " + queue.peek());
        System.out.println("Items: ");
        while (!queue.isEmpty()) {
            System.out.println(queue.remove());
        }
    }
}
