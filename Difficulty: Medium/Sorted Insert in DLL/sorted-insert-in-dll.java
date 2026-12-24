/*
class Node {
    int data;
    Node prev, next;
    Node(int data) {
        this.data = data;
        this.prev = this.next = null;
    }
}
*/
class Solution{
    public Node sortedInsert(Node head, int x){
        
        Node temp=head;
        Node tail=temp;
        
        Node newNode=new Node(x);
        if(temp.data>x){
            newNode.next=head;
            head.prev=newNode;
            head=newNode;
            
            return head;
        }
        
        while(temp != null){
            if(temp.data>x){
                newNode.next=temp;
                temp.prev=newNode;
                
                tail.next=newNode;
                newNode.prev=tail;
                
                return head;
            }
            
            tail=temp;
            temp=temp.next;
        }
        
        newNode.prev=tail;
        tail.next=newNode;
        
        return head;
        
    }
}

