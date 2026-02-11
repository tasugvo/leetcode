class Solution {
    public int removeElement(int[] nums, int val) {
        
        int q = 0;//contador de val

        for(int i = 0 ; i < nums.length ; i++){//vai percorrer nums

            if(nums[i] != val){

                nums[q++] = nums[i];//"q" é incrementado e se adiciona "val == nums[i]" para a posição incrementada em "nums"

            }

        }

        return q;
    }
}