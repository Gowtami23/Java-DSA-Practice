import java.util.*;
class MyStack {
    Queue<Integer> q = new LinkedList<>();
    
    public void push(int x) {    //18   17
        q.add(x);//17  18
        int size= q.size();
        for(int i=0; i<size-1; i++){
            q.add(q.remove());
        }
    }

    public int pop() {
        return q.remove(); //17
    }
    
    public int top() {
        return q.peek(); //18
    }
    
    public boolean empty() {
        return q.isEmpty();
        
    }
}


