class MyLinkedList {

    static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    Node head ;
    int size;
    public MyLinkedList() {
        head = null;
        size = 0;
    }
    
    public int get(int index) {
        if(size ==0 || size <= index) return -1;
        if(index < 0 ){
            return -1;
        }
        Node temp = head;
        for(int i = 0 ; i < index ; i++){
            temp = temp.next;
        }
        return temp.val;
    }
    
    public void addAtHead(int val) {
        Node t = new Node(val);
        if(head == null) {
            head = t;
            size++;
            return;
        }
        t.next = head ;
        head = t;
        size++;
    }
    
    public void addAtTail(int val) {
        Node p = new Node(val);
        Node t = head;
        if(head == null) {
            head = p;
            size++;
            return;
        }
        while(t.next != null){
            t = t.next;
        }
        t.next = p;
        p.next = null;
        size++;
    }
    
    public void addAtIndex(int index, int val) {
        Node n = new Node(val);
        Node temp = head;
        if(index > size) return;
        if(index == 0){
            n.next = head;
            head= n;
            size++;
            return;
        }
        for(int i = 0;i < index - 1 ; i++){
            if(temp.next == null) {
                addAtTail(val);
                return;
            }
            temp = temp.next;
        }
        
        if(temp == null) {
            addAtTail(val);
            size++;
            return ;
        }
        n.next = temp.next;
        temp.next = n;
        size++;
    }
    
    public void deleteAtIndex(int index) {
        if(index < 0 || index >= size)
            return;
        if(index == 0) head = head.next;
        else{ 
            Node  t = head;
            for(int i = 0 ; i< index - 1 ; i++){
                t = t.next;
            }
                t.next = t.next.next;
        }
        size--;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */
