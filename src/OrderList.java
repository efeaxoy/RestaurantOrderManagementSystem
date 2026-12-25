public class OrderList {
    public Node head;
    public Node tail;
    public int size;

    public OrderList(){
        head = null; // because initially list does not contains nothing
        tail = null;
        size = 0;
    }

    public void addOrder(Order o){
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
        if(head == null){
            return;
        }else if(head.data.orderId == id){
            head = head.next;
            if (head == null){tail = null;}
            size -= 1;
        } else {
            Node current = head.next;
            Node previous = head;
            while(current != null){
                if(current.data.orderId == id){
                    previous.next = current.next;
                    if (current == tail){
                        tail = previous;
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
            if(current.data.orderId == id){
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
                if(current.data.orderTime > current.next.data.orderTime){
                    Order temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                }
                current = current.next;

            }

        }
        


    }

}
