import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("==== Restaurant Order Management System ====");
        System.out.println("1. Run all Tests");
        System.out.println("2. Start Restaurant System");
        System.out.println("0. Exit");
        System.out.println("Enter your choice: ");
        int choice = readInt(scanner);
        switch(choice){
            case 1:
                testTask1();
                testTask2();
                testTask3();
                testTask4();
                testEdgeCases();
                break;
            
            case 2:
                runMenu(scanner);
                break;

            case 0:
                System.out.println("Exiting System");
                break;

            default:
                System.out.println("Invalid Choice");
                break;
        }
        scanner.close();
    }

    public static void testTask1(){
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
    }
    
    public static void testTask2(){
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
        System.out.println("\nsize:" + testQueue.size() + "\n\n");
    }

    public static void testTask3(){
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

    public static void testTask4(){
        OrderList testList2 = new OrderList();
        Order o1 = new Order(1,"Efe",1,2,7000L);
        Order o2 = new Order(2,"Merve",2,3,4000L);
        Order o3 = new Order(3,"Tunc",3,2,9000L);
        Order o4 = new Order(4,"Ahmet",4,1,2000L);
        Order o5 = new Order(5,"Hulya",5,3,6000L);

        testList2.addOrder(o1);
        testList2.addOrder(o2);
        testList2.addOrder(o3);
        testList2.addOrder(o4);
        testList2.addOrder(o5);

        System.out.println("\nBefore Sorting");
        testList2.printList();

        testList2.sortByWaitingTime();
        System.out.println("\nAfter Sorting\n");
        testList2.printList();

        RestaurantSystem restaurant = new RestaurantSystem();
        Order order1 = new Order(1, "Efe", 1, 2, 7000L);
        Order order2 = new Order(2, "Merve", 2, 3, 4000L);
        Order order3 = new Order(3, "Tunc", 3, 2, 9000L);
        Order order4 = new Order(4, "Ahmet", 4, 1, 2000L);
        Order order5 = new Order(5, "Hulya", 5, 3, 6000L);
        Order order6 = new Order(6, "Berat", 6, 4, 10000L);
        Order order7 = new Order(7, "Zeynep", 7, 2, 1000L);
        Order order8 = new Order(8, "Mehmet", 8, 5, 8000L);
        Order order9 = new Order(9, "Ali", 9, 1, 3000L);
        Order order10 = new Order(10, "Ayse", 10, 2, 5000L);

        restaurant.addOrder(order1);
        restaurant.addOrder(order2);
        restaurant.addOrder(order3);
        restaurant.addOrder(order4);
        restaurant.addOrder(order5);
        restaurant.addOrder(order6);
        restaurant.addOrder(order7);
        restaurant.addOrder(order8);
        restaurant.addOrder(order9);
        restaurant.addOrder(order10);

        System.out.println("\nActive Orders");
        restaurant.printOrders();

        FoodRequest request1 = new FoodRequest(1, 2, System.currentTimeMillis());
        FoodRequest request2 = new FoodRequest(2, 3, System.currentTimeMillis());
        FoodRequest request3 = new FoodRequest(3, 2, System.currentTimeMillis());
        FoodRequest request4 = new FoodRequest(4, 1, System.currentTimeMillis());
        FoodRequest request5 = new FoodRequest(5,3, System.currentTimeMillis());

        restaurant.addFoodRequest(request1);
        restaurant.addFoodRequest(request2);
        restaurant.addFoodRequest(request3);
        restaurant.addFoodRequest(request4);
        restaurant.addFoodRequest(request5);
        
        System.out.println("\nFood Preparation Requests");
        restaurant.printFoodRequests();

        CompletedOrderRecord completed1 = new CompletedOrderRecord(9, "Ali", System.currentTimeMillis());
        CompletedOrderRecord completed2 = new CompletedOrderRecord(10, "Ayse", System.currentTimeMillis());

        restaurant.addCompletedOrder(completed1);
        restaurant.addCompletedOrder(completed2);

        System.out.println("\nCompleted Orders");
        restaurant.printCompletedOrders();
        System.out.println("\nRemaining Active Orders");
        restaurant.printOrders();

        System.out.println("\nProcessed Food Request");
        restaurant.processFoodRequest();
        restaurant.processFoodRequest();
        restaurant.processFoodRequest();
        restaurant.processFoodRequest();

        System.out.println("\nRemaining Food Requests");
        restaurant.printFoodRequests();
    
        System.out.println("\nSorted Orders by Waiting Time");
        restaurant.sortByWaitingTime();
        restaurant.printOrders();
        restaurant.printStatistics();

        restaurant.removeOrder(5);
        restaurant.printOrders();
        restaurant.printFoodRequests();
        restaurant.printStatistics();

    }

    public static void testEdgeCases(){
        System.out.println("\nEdge Case Tests");
        OrderList emptyList = new OrderList();
        emptyList.removeOrder(1);
        System.out.println("Remove From Empty List: " + emptyList.size());

        System.out.println("Search for nonexistent order: " + emptyList.findOrder(99));
        
        emptyList.sortByWaitingTime();
        System.out.println("Sorted empty list: " + emptyList.size());
   
        Order o1 = new Order(1, "TEST", 1, 1, 9000L);
        Order o2 = new Order(2, "TEST2", 2, 2, 8000L);
        Order o3 = new Order(3, "TEST3", 3, 3, 7000L);
        Order o4 = new Order(4, "TEST4", 4, 4, 6000L);


        emptyList.addOrder(o1);
        emptyList.sortByWaitingTime();
        System.out.println("Size of the list: " + emptyList.size());
        emptyList.removeOrder(1);
        System.out.println("Size of the list: " + emptyList.size());
        emptyList.addOrder(o1);
        System.out.println("Size of the list: " + emptyList.size());
        emptyList.printList();
        emptyList.addOrder(o2);
        emptyList.addOrder(o3);
        emptyList.removeOrder(1);
        emptyList.printList();
        emptyList.removeOrder(3);
        emptyList.printList();
        emptyList.addOrder(o4);
        emptyList.printList();
        System.out.println("size of list:" + emptyList.size());

        FoodQueue emptyQueue = new FoodQueue();
        System.out.println("Dequeue from empty queue: " + emptyQueue.dequeue());
        System.out.println("queue size: " + emptyQueue.size());

        FoodRequest r1 = new FoodRequest(1, 1, 1000L);
        emptyQueue.enqueue(r1);
        System.out.println("size of queue:" + emptyQueue.size());
        emptyQueue.dequeue();
        System.out.println("size of queue:" + emptyQueue.size());
        emptyQueue.enqueue(r1);
        emptyQueue.printQueue();
        System.out.println("size of queue:" + emptyQueue.size());

        CompletedOrderStack emptyStack = new CompletedOrderStack();
        System.out.println(emptyStack.pop());
        System.out.println(emptyStack.peek());

        CompletedOrderRecord t1 = new CompletedOrderRecord(1, "Test", 5000L);
        emptyStack.push(t1);
        System.out.println(emptyStack.peek());
        System.out.println(emptyStack.pop());
        System.out.println(emptyStack.peek());
        emptyStack.push(t1);
        emptyStack.printStack();

        OrderList equalTimeList = new OrderList();
        Order or1 = new Order(1, "test1", 1, 1, 5000L);
        Order or2 = new Order(2, "test2", 2, 2, 2000L);
        Order or3 = new Order(3, "test3", 3, 3, 5000L);

        equalTimeList.addOrder(or1);
        equalTimeList.addOrder(or2);
        equalTimeList.addOrder(or3);

        equalTimeList.printList();
        equalTimeList.sortByWaitingTime();
        equalTimeList.printList();


        FoodQueue testQueue = new FoodQueue();
        FoodRequest req1 = new FoodRequest(1, 2, 1000L);
        FoodRequest req2 = new FoodRequest(2, 3, 2000L);
        FoodRequest req3 = new FoodRequest(1, 1, 3000L);
        FoodRequest req4 = new FoodRequest(3, 4, 4000L);
        testQueue.enqueue(req1);
        testQueue.enqueue(req2);
        testQueue.enqueue(req3);
        testQueue.enqueue(req4);

        testQueue.printQueue();

        testQueue.removeRequestByOrderId(1);
        testQueue.printQueue();

        System.out.println("Size: " + testQueue.size());

    }

    public static void runMenu(Scanner scanner){
        RestaurantSystem restaurant = new RestaurantSystem();
        boolean running = true;
        while(running){
            System.out.println("==== Restaurant Order Management System ====");
            System.out.println("1. Add Order");
            System.out.println("2. Cancel Order");
            System.out.println("3. Find Order");
            System.out.println("4. Display Active Orders");
            System.out.println("5. Add Food Request");
            System.out.println("6. Process Food Request");
            System.out.println("7. Display Food Requests");
            System.out.println("8. Complete Order");
            System.out.println("9. Display Completed Orders");
            System.out.println("10. Sort orders by waiting time");
            System.out.println("11. Display Statistics");
            System.out.println("0. Exit");

            int choice = readInt(scanner);
            switch(choice){
                case 0:
                    running = false;
                    break;
                
                case 1:
                    System.out.println("Enter Order Id: ");
                    int orderId = readPositiveInt(scanner);
                    scanner.nextLine();
                    System.out.println("Enter Customer Name: ");
                    String customerName = scanner.nextLine();
                    while(customerName.isBlank()){
                        System.out.println("Customer name cannot be empty. Enter name again: ");
                        customerName = scanner.nextLine();
                    }
                    System.out.println("Enter Table Number: ");
                    int tableNumber = readPositiveInt(scanner);
                    System.out.println("Enter Item Count: ");
                    int itemCount = readPositiveInt(scanner);

                    long orderTime = System.currentTimeMillis();

                    Order o = new Order(orderId, customerName, tableNumber, itemCount, orderTime);
                    restaurant.addOrder(o);
                    break;

                case 2:
                    System.out.println("Enter Order Id: ");
                    int input = readPositiveInt(scanner);
                    restaurant.removeOrder(input);
                    break;

                case 3:
                    System.out.println("Enter Order Id:");
                    int id = readPositiveInt(scanner);
                    Order foundOrder = restaurant.findOrder(id);
                    if(foundOrder == null){
                        System.out.println("Order not found");
                    }else{
                        System.out.println(foundOrder);
                    }
                    break;

                case 4:
                    restaurant.printOrders();
                    break;

                case 5:
                    System.out.println("Enter Order Id: ");
                    int ord1 = readPositiveInt(scanner);
                    System.out.println("Enter Food Request Count");
                    int reqcount = readPositiveInt(scanner);
                    long reqtime = System.currentTimeMillis();

                    FoodRequest fr = new FoodRequest(ord1, reqcount, reqtime);
                    restaurant.addFoodRequest(fr);
                    break;                    

                case 6:
                    restaurant.processFoodRequest();
                    break;
                
                case 7:
                    restaurant.printFoodRequests();
                    break;
                
                case 8:
                    System.out.println("Enter Order Id");
                    int completedId = readPositiveInt(scanner);
                    Order completedOrder = restaurant.findOrder(completedId);
                    if(completedOrder == null){
                        System.out.println("Order not found");
                    } else {
                        String completedCustomerName = completedOrder.getCustomerName();
                        long completionTime = System.currentTimeMillis();
                        CompletedOrderRecord record = new CompletedOrderRecord(completedId, completedCustomerName, completionTime);
                        restaurant.addCompletedOrder(record);
                         System.out.println("Order completed");
                    }
                    break;

                case 9:
                    restaurant.printCompletedOrders();
                    break;
                    
                case 10:
                    restaurant.sortByWaitingTime();
                    break;

                case 11:
                    restaurant.printStatistics();
                    break;
                
                default:
                    System.out.println("Invalid Choice");
                    break;

            }




        }




    }

    public static int readInt(Scanner scanner){
        while(scanner.hasNextInt() == false){
            System.out.println("Invalid input. Enter a number:");
            scanner.next();
        }
        return scanner.nextInt();
    }

    public static int readPositiveInt(Scanner scanner){
        int value = readInt(scanner);
        while(value <= 0){
            System.out.println("Enter a positive integer:");
            value = readInt(scanner);
        }
        return value;
    }
}