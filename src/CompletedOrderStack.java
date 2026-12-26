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

    public CompletedOrderRecord pop(){ // show us top and delete it
        if(top == null){
            return null;
        }
        CompletedOrderRecord r = top.data; // holds top's data 

        top = top.next; //moves top's reference to next node
        return r;

    }

    public CompletedOrderRecord peek(){ // show us top record not delete it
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
