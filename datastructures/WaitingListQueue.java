package datastructures;

import java.util.LinkedList;
import java.util.Queue;

public class WaitingListQueue {
    private Queue<String> waitingList = new LinkedList<>();

    public void add(String name) {
        waitingList.add(name);
        System.out.println("Added to waiting list. Message sent.");
    }

    public void process() {
        if (!waitingList.isEmpty()) {
            System.out.println("Slot assigned to " + waitingList.poll());
        }
    }
}
