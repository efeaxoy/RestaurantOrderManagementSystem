public class RestaurantSystem {
    private final OrderList orderList;
    private final FoodQueue foodQueue;
    private final CompletedOrderStack completedOrderStack;

    public RestaurantSystem(){
        orderList = new OrderList();
        foodQueue = new FoodQueue();
        completedOrderStack = new CompletedOrderStack();
    }

    public void addOrder(Order order){
        orderList.addOrder(order);

    }

    public void addFoodRequest(FoodRequest request){
        foodQueue.enqueue(request);

    }

    public void addCompletedOrder(CompletedOrderRecord record){
        // adding the completed order to stack and removing it from the list of active orders 
        completedOrderStack.push(record);
        orderList.removeOrder(record.getOrderId());
    }

    public void processFoodRequest(){ // next order request's be processed with fifo
        FoodRequest foodRequest;
        foodRequest = foodQueue.dequeue();
        if (foodRequest == null){
            System.out.println("Order queue is empty");
        } else{
            System.out.println(foodRequest);
        }
    }

    public void printOrders(){
        orderList.printList();
    }

    public void printFoodRequests(){
        foodQueue.printQueue();
    }

    public void printCompletedOrders(){
        completedOrderStack.printStack();
    }

    public void sortByWaitingTime(){
        orderList.sortByWaitingTime();
    }

}
