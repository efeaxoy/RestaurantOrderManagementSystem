public class Node {
    private Order data;
    public Node next;

    public Node(Order data){
        this.data = data;
        next = null;

    }
    public Node getNextNode(){
        return this.next;
    }
    public Order getData(){
        return this.data;
    }
    public void setNextNode( Node nextNode){
        this.next = nextNode;
    }
    
}
