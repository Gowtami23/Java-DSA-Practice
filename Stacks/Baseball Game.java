class Solution {
    public int calPoints(String[] operations) {
       Stack<Integer> s = new Stack<>();
       for(String op: operations){
        if(op.equals("C")){
            s.pop();
        }
        else if(op.equals("D")){
            int top=s.peek();
            s.push(top * 2);
        } 
        else if(op.equals("+")){
            int top1=s.pop();
            int top2=s.peek();
            s.push(top1);
            s.push(top1+top2);
        }
        else{
            s.push(Integer.parseInt(op));
        }
       } 
       int sum=0;
       while(!s.isEmpty()){
        sum+=s.pop();
       }
       return sum;
    }
}
