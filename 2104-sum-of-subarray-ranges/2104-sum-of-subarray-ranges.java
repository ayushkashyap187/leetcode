class Solution {
    int[] pge;
    int[] nge;
    int[] pse;
    int[] nse;
    public long subArrayRanges(int[] nums) {
        int n=nums.length;

        pge(nums);
        nge(nums);
        pse(nums);
        nse(nums);
        
        long minsum = 0;
        for (int i = 0; i < n; i++) {
            long left = i - pse[i];
            long right = nse[i] - i;
            minsum += (long) nums[i] * left * right;
        }
        long maxsum=0;
        for(int i=0;i<n;i++){
            long left=i-pge[i];
            long right=nge[i]-i;
            maxsum+= (long)left*right*nums[i];
        }

        return maxsum-minsum;
    }
    int[] pge(int[] nums){
        int n=nums.length;
        pge=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && nums[st.peek()]<nums[i]) st.pop();

            if(st.isEmpty()) pge[i]=-1;
            else pge[i]=st.peek();

            st.push(i);
        }
        return pge;
    }
    
    int[] nge(int[] nums){
        int n=nums.length;
        Stack<Integer> st=new Stack<>();

        nge=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()] <= nums[i]) st.pop();

            nge[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return nge;
    }
    int[] pse(int[] nums){
        int n=nums.length;
        pse=new int[n];
        Stack<Integer> st=new Stack<>();

        for(int i=0;i<n;i++){
            while(!st.isEmpty() && nums[st.peek()]>nums[i]) st.pop();

            pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return pse;
    }
    int[] nse(int[] nums){
        int n=nums.length;
        Stack<Integer> st=new Stack<>();

        nse=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()] >= nums[i]) st.pop();

            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return nse;
    }
}