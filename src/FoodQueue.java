public class FoodQueue {
    private FoodRequestNode front;
    private FoodRequestNode rear;
    private int size;

    public FoodQueue(){ // initially queue is empty
        front = null;
        rear = null;
        size = 0;
    }

    public void enqueue(FoodRequest request){ // adding on the rear 
        FoodRequestNode node = new FoodRequestNode(request);

        if(front == null){
            front = node;
            rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
        size += 1;
    }

    public FoodRequest dequeue(){ // delete first node 
        if(front == null){
            return null;
        }
        FoodRequest fr = front.data;
        front = front.next;
        if(front == null){
            rear = null;
        }
        size -= 1;
        return fr;
    }

    public int size(){ // show us queue's size
        return size;
    }

    public void printQueue(){
        FoodRequestNode current;
        current = front;
        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void removeRequestByOrderId(int id){
        int initialSize = size;
        for(int i = 0; i < initialSize; i++){
            FoodRequest request;
            request = dequeue();
            if(request.getOrderId() != id){
                enqueue(request);
            }
        }
    }

}
