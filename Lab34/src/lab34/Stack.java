package lab34;


public class Stack {
    private Node top;
    private int size;
    
    public Stack(){
        this.top = null;
        this.size = 0;
    }

    public void push(int value){
        Node node = new Node(value);
        node.setNext(top);
        this.top = node;
        this.size++;
    }   
    
    public int pop(){
        if(this.isEmpty()){
            return -1;
        }
        int val = this.top.getItem();
        this.top = this.top.getNext();
        this.size--;
        return val;
    }
    
    public boolean isEmpty(){
        return this.size == 0;
    }
    
    public int numOfElement(){
        return this.size;
    }
    
    public int search(int value){
        int index = 1;
        Node current = this.top;
        while(current != null && current.getItem() != value){
            current = current.getNext();
            index++;
        }
        if(current != null){
            return index;
        }
        return 0;
    }
    
    public void display(){
        if(this.size == 0){
            System.out.println("Stack rong");
            return;
        }
        Node current = this.top;
        while(current != null){
            System.out.print(current.getItem() + " ");
            current = current.getNext();
        }
        System.out.println();
    }
    
    public Node getTop() {
        return top;
    }

    public int getSize() {
        return size;
    }
    
}

class Node {
    private int item;
    private Node next;
    
    public Node(){
        this.item = 0;
        this.next = null;
    }
    
    public Node(int value){
        this.item = value;
        this.next = null;
    }

    public int getItem() {
        return item;
    }

    public void setItem(int item) {
        this.item = item;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
   
}