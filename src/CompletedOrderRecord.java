public class CompletedOrderRecord {
    public int orderId;
    public String customerName;
    public long completionTime;

    public CompletedOrderRecord(int orderId, String customerName, long completionTime){
        this.orderId = orderId;
        this.customerName = customerName;
        this.completionTime = completionTime;
    }

     @Override
    public String toString() {
       return "OrderID: " +orderId + " | Customer: " + customerName + " | Completion Time: " + completionTime;
    }

}
