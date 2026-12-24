public class FoodQueue {
    public FoodRequestNode front;
    public FoodRequestNode rear;
    public int size;

    public FoodQueue(){
        front = null;
        rear = null;
        size = 0;
    }

    public void enqueue(FoodRequest request){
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

    public FoodRequest dequeue(){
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

    public int size(){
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

}
