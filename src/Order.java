public class Order {
    private int orderId; // unique order number
    private String customerName;
    private int tableNumber;
    private int itemCount; //amount of food
    private long orderTime; //time of order creation


    public Order(int orderId, String customerName, int tableNumber, int itemCount, long orderTime){
        this.orderId = orderId;
        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.itemCount = itemCount;
        this.orderTime = orderTime;
    }
    public int getOrderId() {
        return orderId;
    }
    public String getCustomerName() {
        return customerName;
    }
    public int getTableNumber() {
        return tableNumber;
    }
    public int getItemCount() {
        return itemCount;
    }
    public long getOrderTime() {
        return orderTime;
    }
    @Override
    public String toString() {
       return "OrderID: " +orderId + " | Customer: " + customerName + " | Table: " + tableNumber + " | Items: " + itemCount + " | Order Time: " + orderTime;
    }

}
