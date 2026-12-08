class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
       Stack<Integer> s= new Stack<>();
       HashMap<Integer, Integer> map = new HashMap<>();
       for(int i=0; i<nums2.length; i++){
        while(!s.isEmpty() && nums2[i]>s.peek()){
            map.put(s.pop(), nums2[i]);
        }
        s.push(nums2[i]);
       }
        
        while(!s.isEmpty()){
            map.put(s.pop(), -1);
        }
        int[] ans= new int[nums1.length];
        for(int j=0; j<nums1.length; j++){
            ans[j] = map.get(nums1[j]);
        }
     
       
          return ans;
    }
}
