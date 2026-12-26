public class CompletedOrderStack {
    private CompletedOrderNode top;

    public CompletedOrderStack(){
        top = null;
    
    }

    public void push(CompletedOrderRecord r){
        CompletedOrderNode node = new CompletedOrderNode(r);
        node.next = top;
        top = node;
    }

    public CompletedOrderRecord pop(){ // return top and remove it
        if(top == null){
            return null;
        }
        CompletedOrderRecord r = top.data; // holds top's data 

        top = top.next; //moves top's reference to next node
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

}
