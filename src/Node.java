public class Node {
    private Order data;
    public Node next;

    public Node(Order data){
        this.data = data;
        next = null;
    }
    public Order getData(){
        return this.data;
    }
}
