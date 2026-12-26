public class CompletedOrderNode {
    final CompletedOrderRecord data;
    CompletedOrderNode next;


    public CompletedOrderNode(CompletedOrderRecord data){
        this.data = data;
        next = null;
    }

}
