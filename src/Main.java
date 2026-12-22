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


    }
}