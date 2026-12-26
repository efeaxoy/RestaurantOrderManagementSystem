public class FoodRequestNode {
    final FoodRequest data;
    FoodRequestNode next;

    public FoodRequestNode(FoodRequest data){
        this.data = data;
        next = null;
    }
}
