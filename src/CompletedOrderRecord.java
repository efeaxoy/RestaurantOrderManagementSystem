public class CompletedOrderRecord {
    private final int orderId;
    private final String customerName;
    private final long completionTime;

    public CompletedOrderRecord(int orderId, String customerName, long completionTime){
        this.orderId = orderId;
        this.customerName = customerName;
        this.completionTime = completionTime;
    }

    public int getOrderId(){
        return orderId;
    }

     @Override
    public String toString() {
       return "OrderID: " +orderId + " | Customer: " + customerName + " | Completion Time: " + completionTime;
    }

}
