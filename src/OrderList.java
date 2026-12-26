public class OrderList {
    private Node head;
    private Node tail;
    private int size;

    public int size(){
        return size;
    }

    public OrderList(){ //initially the list is empty 
        head = null; 
        tail = null;
        size = 0;
    }

    public void addOrder(Order o){ // add elements without traversing the list by using tail
        Node node = new Node(o);
        if(head == null){
            head = node;
            tail = node;
        } else{
            tail.next = node;
            tail = node;
        }
        size += 1;
    }

    public void removeOrder(int id){
        if(head == null){ // If list is empty, its mean there is no element to delete
            return; 
        }else if(head.data.getOrderId() == id){
            head = head.next;
            if (head == null){
                tail = null;
            }
            size -= 1;
        } else {
            Node current = head.next;
            Node previous = head;
            while(current != null){
                if(current.data.getOrderId() == id){
                    previous.next = current.next;
                    if (current == tail){
                        tail = previous; // when the delete a last node, tail updated
                    }
                    size -= 1;
                    return;
                }else {
                    previous = current;
                    current = current.next;
                }
            }
        }
    }

    public Order findOrder(int id){
        Node current = head;
        while(current != null){
            if(current.data.getOrderId() == id){
                return current.data;
            }else{
                current = current.next;
            }
        }
        return null;
    }

    public void printList(){
        Node current = head;
        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }
    public void sortByWaitingTime(){
        for(int i = 0; i < size - 1; i++){
            Node current = head;

            while(current.next != null){
                if(current.data.getOrderTime() > current.next.data.getOrderTime()){
                    //swap order references without changing node connections
                    Order temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                }
                current = current.next;

            }

        }
        


    }

}
