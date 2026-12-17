/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PROJECTAKHIR;

/**
 *
 * @author LENOVO
 */
public class QueueFIFO {

    private Node front;
    private Node rear;
    private int size;

    public QueueFIFO() {
        front = null;
        rear = null;
        size = 0;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }

    public void enqueue(MaintenanceRecord data) {
        Node newNode = new Node(data);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        size++;
    }

    public MaintenanceRecord dequeue() {
        if (isEmpty()) {
            return null;
        }

        MaintenanceRecord data = front.data;

        front = front.next;

        if (front == null) {
            rear = null;
        }
        size--;

        return data;
    }

    public Node getFront() {
        return front;
    }
}
