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
        int id = order.getOrderId();
        Order existOrder = orderList.findOrder(id);
        if(existOrder == null && !completedOrderStack.containsOrderId(id)){
            orderList.addOrder(order);
        } else{
            System.out.println("Order Id already exists");
        }
    }

    public void removeOrder(int id){
        if(orderList.findOrder(id) == null){
            System.out.println("Order not found");
        }else{
            orderList.removeOrder(id);
            foodQueue.removeRequestByOrderId(id);
            System.out.println("Order Cancelled");
        }
    }

    public void addFoodRequest(FoodRequest request){
        int id = request.getOrderId();
        Order existOrder = orderList.findOrder(id);
        if (existOrder == null){
            System.out.println("Order Not Found");
        } else {
            foodQueue.enqueue(request);
        }
    }

    public void addCompletedOrder(CompletedOrderRecord record){
        // adding the completed order to stack and removing it from the list of active orders 
        int id = record.getOrderId();
        Order existOrder = orderList.findOrder(id);
        if(existOrder == null){
            System.out.println("Order not Found");
        } else {
            completedOrderStack.push(record);
            orderList.removeOrder(id);
            foodQueue.removeRequestByOrderId(id);
        }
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

    public Order findOrder(int id){
        return orderList.findOrder(id);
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

    public void printStatistics(){
        System.out.println("==== Restaurant Statistics ====");
        System.out.println("Active Orders: " + orderList.size());
        System.out.println("Pending Food Requests: " + foodQueue.size());
        System.out.println("Completed Orders: " + completedOrderStack.size());
        System.out.println("Total Orders: " + (completedOrderStack.size() + orderList.size()));
        System.out.println("===============================");
    }

}
