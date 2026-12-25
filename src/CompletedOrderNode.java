public class CompletedOrderNode {
    CompletedOrderRecord data;
    CompletedOrderNode next;


    public CompletedOrderNode(CompletedOrderRecord data){
        this.data = data;
        next = null;
    }

}
