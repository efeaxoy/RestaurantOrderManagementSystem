public class FoodRequestNode {
    public FoodRequest data;
    public FoodRequestNode next;

    public FoodRequestNode(FoodRequest data){
        this.data = data;
        next = null;
    }
}
