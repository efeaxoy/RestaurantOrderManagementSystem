public class OrderList {
    private Node head;
    private Node tail;
    private int size;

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
        }else if(head.getData().getOrderId() == id){
            head = head.next;
            if (head == null){tail = null;}
            size -= 1;
        } else {
            Node current = head.next;
            Node previous = head;
            while(current != null){
                if(current.getData().getOrderId() == id){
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
            if(current.getData().getOrderId() == id){
                return current.getData();
            }else{
                current = current.next;
            }
        }
        return null;
    }

    public void printList(){
        Node current = head;
        while(current != null){
            System.out.println(current.getData());
            current = current.next;
        }
    }

}
