package LINKEDLIST;

public class CLL {

    public class Node{
        int val;
        Node next;
        public Node(int value){
            this.val=value;
        }
    }
    private Node head;
    private Node tail;


    public void insertLast(int value){
        Node node = new Node(value);
        if (head==null){
            head = node;
            tail=node;
        }
        tail.next =node ;
        node.next=head;
        tail = node;
    }

    public void insertRec(int val , int index){
        Node node = new Node(val);
        if (index==0){

        }
    }

    public void display(){
        Node temp =head;
        do{
            System.out.print(temp.val + "->");
            temp=temp.next;
        }
        while (temp != head);
        System.out.print("head");
    }
    public void delete (int value){
         Node node = head;
         if (node == null ){
             return;
         }
         // check head
        if (head.val == value){
            head=head.next;
            tail.next=head;
            return;
        }
        do{
            Node n = node.next;
            if(n.val == value){
                node.next=n.next;
                break;
            }
        }
        while(node != head);
    }



    static void main(String[] args) {
        CLL list = new CLL();
        list.insertLast(4);
        list.insertLast(3);
        list.insertLast(2);
        list.delete(3);
        list.display();
    }
}