/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PROJECTAKHIR;

/**
 *
 * @author LENOVO
 */
public class Node {
    MaintenanceRecord data;
    Node next;
    
    public Node (MaintenanceRecord data){
        this.data = data;
        this.next = null;
    }
}
