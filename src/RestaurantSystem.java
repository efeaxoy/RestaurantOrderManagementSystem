public class RestaurantSystem {
    OrderList orderList;
    FoodQueue foodQueue;
    CompletedOrderStack completedOrderStack;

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
        completedOrderStack.push(record);
        orderList.removeOrder(record.orderId);
    }

    public void processFoodRequest(){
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
