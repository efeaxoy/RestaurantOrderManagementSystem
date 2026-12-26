public class Order {
    private final int orderId; // unique order number
    private final String customerName;
    private final int tableNumber;
    private int itemCount; //amount of food
    private final long orderTime; //time of order creation

    public Order(int orderId, String customerName, int tableNumber, int itemCount, long orderTime){
        this.orderId = orderId;
        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.itemCount = itemCount;
        this.orderTime = orderTime;
    }

    public int getOrderId(){
        return orderId;
    }
    public long getOrderTime(){
        return orderTime;
    }
    public String getCustomerName(){
        return customerName;
    }

    @Override
    public String toString() {
       return "OrderID: " +orderId + " | Customer: " + customerName + " | Table: " + tableNumber + " | Items: " + itemCount + " | Order Time: " + orderTime;
    }

}
