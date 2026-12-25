public class Main{
    public static void main(String[] args){
        OrderList testList = new OrderList(); // Create list
        Order order1 = new Order(1, "Efe", 1, 4, System.currentTimeMillis()); //Create order 
        Order order2 = new Order(2, "Zeynep", 2, 2, System.currentTimeMillis()); //Create order 
        Order order3 = new Order(3, "Merve", 3, 3, System.currentTimeMillis()); //Create order 
        Order order4 = new Order(4, "Tunc", 4, 2, System.currentTimeMillis()); //Create order 
        Order order5 = new Order(5, "Berat", 5, 5, System.currentTimeMillis()); //Create order 

        System.out.println("all order");
        testList.addOrder(order1); // adding order a list
        testList.addOrder(order2);
        testList.addOrder(order3);
        testList.addOrder(order4);
        testList.addOrder(order5);

        testList.printList();

        System.out.println("\nRemoved 2\n");
        testList.removeOrder(2); // removing order a list
        
        

        System.out.println("searched");
        System.out.println(testList.findOrder(3)); // find order in list
        
        System.out.println("\nCurrent Order List");
        testList.printList(); // print list members 

        System.out.println("");
        FoodQueue testQueue = new FoodQueue();
        FoodRequest r1 = new FoodRequest(1, 2, System.currentTimeMillis());
        FoodRequest r2 = new FoodRequest(2, 1, System.currentTimeMillis());
        FoodRequest r3 = new FoodRequest(3, 3, System.currentTimeMillis());
        FoodRequest r4 = new FoodRequest(4, 4, System.currentTimeMillis());
        FoodRequest r5 = new FoodRequest(5, 5, System.currentTimeMillis());
        FoodRequest r6 = new FoodRequest(6, 2, System.currentTimeMillis());
        FoodRequest r7 = new FoodRequest(7, 1, System.currentTimeMillis());
        FoodRequest r8 = new FoodRequest(8, 3, System.currentTimeMillis());
        System.out.println("all requests");
        testQueue.enqueue(r1);
        testQueue.enqueue(r2);
        testQueue.enqueue(r3);
        testQueue.enqueue(r4);
        testQueue.enqueue(r5);
        testQueue.enqueue(r6);
        testQueue.enqueue(r7);
        testQueue.enqueue(r8);

        testQueue.printQueue();
        System.out.println("\nProcessed Requests");
        System.out.println(testQueue.dequeue());
        System.out.println(testQueue.dequeue());
        System.out.println(testQueue.dequeue());
    
        System.out.println("Remaining requests");
        testQueue.printQueue();
        System.out.println("\n size:" + testQueue.size());



        CompletedOrderStack testStack = new CompletedOrderStack();
        CompletedOrderRecord s1 = new CompletedOrderRecord(123, "Efe", System.currentTimeMillis());
        CompletedOrderRecord s2 = new CompletedOrderRecord(1234, "Merve", System.currentTimeMillis());
        CompletedOrderRecord s3 = new CompletedOrderRecord(12345, "Tunc", System.currentTimeMillis());
        CompletedOrderRecord s4 = new CompletedOrderRecord(234, "Ahmet", System.currentTimeMillis());
        CompletedOrderRecord s5 = new CompletedOrderRecord(456, "Hulya", System.currentTimeMillis());


        testStack.push(s1);
        testStack.push(s2);
        testStack.push(s3);
        testStack.push(s4);
        testStack.push(s5);
        System.out.println("All completed order");
        testStack.printStack();
        System.out.println("Popped records");
        System.out.println(testStack.pop());
        System.out.println(testStack.pop());

        System.out.println("viewed order");
        System.out.println(testStack.peek());

        System.out.println("Remaining Stack");

        testStack.printStack();











    }
}