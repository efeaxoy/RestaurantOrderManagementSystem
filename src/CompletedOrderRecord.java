public class CompletedOrderRecord {
    public int orderId;
    public String customerName;
    public long completionTime;

    public CompletedOrderRecord(int orderId, String customerName, long completionTime){
        this.orderId = orderId;
        this.customerName = customerName;
        this.completionTime = completionTime;
    }

    public int getOrderId(){
        return orderId;
    }

    public String getCustomerName(){
        return customerName;
    }

    public long getCompletionTime(){
        return completionTime;
    }

     @Override
    public String toString() {
       return "OrderID: " +orderId + " | Customer: " + customerName + " | Completion Time: " + completionTime;
    }

}
