public class Order {
    public int orderId; // unique order number
    public String customerName;
    public int tableNumber;
    public int itemCount; //amount of food
    public long orderTime; //time of order creation

    public Order(int orderId, String customerName, int tableNumber, int itemCount, long orderTime){
        this.orderId = orderId;
        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.itemCount = itemCount;
        this.orderTime = orderTime;
    }

    @Override
    public String toString() {
       return "OrderID: " +orderId + " | Customer: " + customerName + " | Table: " + tableNumber + " | Items: " + itemCount + " | Order Time: " + orderTime;
    }

}
