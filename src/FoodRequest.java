public class FoodRequest {
    private final int orderId;
    private final int FoodRequestCount;
    private final long requestTime;

    public FoodRequest(int orderId, int FoodRequestCount, long requestTime){
        this.orderId = orderId;
        this.FoodRequestCount = FoodRequestCount;
        this.requestTime = requestTime;
    }

    @Override
    public String toString() {
       return "OrderID: " +orderId + " | Food Request Count: " + FoodRequestCount + " | Request Time: " + requestTime;
    }


}
