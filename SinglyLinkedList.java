/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PROJECTAKHIR;

/**
 *
 * @author LENOVO
 */
public class SinglyLinkedList {
    private Node head;
    private Node tail;
    private int size;
    
    public SinglyLinkedList(){
        head = null;
        tail = null;
        size = 0;
    }
    
    public boolean isEmpty(){
        return head == null;
    }
    public int size(){
        return size;
    }
    
    public void addLast(MaintenanceRecord data){
        Node newNode = new Node(data);
        
        if(isEmpty()){
            head = newNode;
            tail = newNode;
        }else{
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }
    
    public MaintenanceRecord searchByKode(String kodeAlat){
        Node current = head;
        
        while (current != null){
            if (current.data.getKodeAlat().equalsIgnoreCase(kodeAlat)){
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    
    public Node getHead(){
        return head;
    }
    
    
    public boolean removeById(String id) {
        if (head == null) {
            return false;
        }

        // Jika data yang dihapus berada di node pertama
        if (head.data.getIdPemeliharaan().equals(id)) {
            head = head.next;
            size--;

            if (head == null) {
                tail = null;
            }

            return true;
        }

        Node current = head;

        while (current.next != null) {
            if (current.next.data.getIdPemeliharaan().equals(id)) {
                Node hapus = current.next;
                current.next = hapus.next;

                if (hapus == tail) {
                    tail = current;
                }

                size--;
                return true;
            }

            current = current.next;
        }

        return false;
    }

}
