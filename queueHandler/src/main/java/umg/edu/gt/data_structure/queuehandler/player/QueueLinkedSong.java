package umg.edu.gt.data_structure.queuehandler.player;

import umg.edu.gt.data_structure.queuehandler.model.Song;

public class QueueLinkedSong {

    private NodeSong head;
    private NodeSong tail;
    private int size;

    private static class NodeSong {
        Song data;
        NodeSong next;
        NodeSong(Song data) { this.data = data; }
    }

    public boolean isEmpty() { return size == 0; }
    public int size()        { return size; }

    public void enqueue(Song song) {
        NodeSong node = new NodeSong(song);
        if (isEmpty()) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public void enqueueFirst(Song song) {
        NodeSong node = new NodeSong(song);
        if (isEmpty()) {
            head = tail = node;
        } else {
            node.next = head;
            head = node;
        }
        size++;
    }

    public Song dequeue() {
        if (isEmpty()) throw new IllegalStateException("Queue vacia");
        Song data = head.data;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return data;
    }

    public Song peek() {
        if (isEmpty()) throw new IllegalStateException("Queue vacia");
        return head.data;
    }
}