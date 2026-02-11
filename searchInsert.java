class Solution {
    public int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (nums[mid] == target) {
                return mid; // Se encontrou o target, retorna o índice
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        // Se chegou aqui, significa que o target não foi encontrado
        // O índice onde o target seria inserido é o mesmo que a posição 'left'
        return left;
    }
}