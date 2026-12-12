
class MyLinkedList {
    class Node{
        int data;
        Node next;
        Node(int data ){
            this.data=data;
            this.next=null;
        }
    }
    Node head;
    public MyLinkedList() {
        head =null;
    }

    public int get(int index) {
       if(index<0){
        return -1;
       }
       Node temp = head; 
       for(int i=0;i<index && temp!=null;i++){
        temp = temp.next;
       }
       if(temp==null){
        return -1;
       }
       return temp.data;
    }


    public void addAtHead(int val) {
        Node newnode = new Node(val);

        newnode.next=head;
        head =newnode;
    }
    public void addAtTail(int val) {
        Node lastnode = new Node(val);
        if(head==null){
            head=lastnode;
            return;
        }

        Node temp=head;
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next=lastnode;
    }
    public void addAtIndex(int index,int val) {
       if(index<=0){
        addAtHead(val);
        return;
       }
       Node temp=head;
       for(int i=0;i<index-1 && temp!=null;i++){
        temp = temp.next;
       }
       if(temp==null){
        return;
       }
       Node newnode = new Node(val);
       newnode.next = temp.next;
       temp.next = newnode;

    }
    public void deleteAtIndex(int index) {
       if(index<0 || head==null){
        return;
       }
       if(index==0){
        head =  head.next;
        return;
       }
       Node temp = head;

       for(int i=0;i<index-1 && temp!=null;i++){
        temp=temp.next;
       }
       if(temp == null || temp.next==null){
        return;
       }
       temp.next = temp.next.next;
    }
}