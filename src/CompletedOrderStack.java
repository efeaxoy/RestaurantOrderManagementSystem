public class CompletedOrderStack {
    private CompletedOrderNode top;
    private int size;

    public CompletedOrderStack(){
        top = null;
        size = 0;
    
    }

    public void push(CompletedOrderRecord r){
        CompletedOrderNode node = new CompletedOrderNode(r);
        node.next = top;
        top = node;
        size += 1;
    }

    public CompletedOrderRecord pop(){ // return top and remove it
        if(top == null){
            return null;
        }
        CompletedOrderRecord r = top.data; // holds top's data 

        top = top.next; //moves top's reference to next node
        size -= 1;
        return r;

    }

    public CompletedOrderRecord peek(){ // return top record not remove it
        if(top == null){
            return null;
        } else{
            return top.data;
        }
    }

    public void printStack(){
        CompletedOrderNode current = top;
        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }
    public int size(){
        return size;
    }

    public boolean containsOrderId(int id){
        CompletedOrderNode current = top;
        while(current != null){
            if (current.data.getOrderId() == id){
                return true;
            }else {
            current = current.next;
            }
        }   
        return false;
    } 

}
