public class FoodRequest {
    public int orderId;
    public int FoodRequestCount;
    public long requestTime;

    public FoodRequest(int orderId, int FoodRequestCount, long requestTime){
        this.orderId = orderId;
        this.FoodRequestCount = FoodRequestCount;
        this.requestTime = requestTime;
    }

    public int getOrderId() {
        return orderId;
    }
    public int getFoodRequestCount() {
        return FoodRequestCount;
    }
    public long getRequestTime() {
        return requestTime;
    }

    @Override
    public String toString() {
       return "OrderID: " +orderId + " | Food Request Count: " + FoodRequestCount + " | Request Time: " + requestTime;
    }


}
