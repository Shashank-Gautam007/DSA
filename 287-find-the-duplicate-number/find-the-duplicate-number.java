class Solution {
    // public int findDuplicate(int[] nums) {
    //     for(int i = 0; i<nums.length-1; i++){
    //         for(int j = i+1; j<nums.length; j++){
    //             if(nums[i] == nums[j]){
    //                 return nums[i];
    //             }
    //         }
            
    //     }

    //     return -1;
        
    // }


    public int findDuplicate(int[] nums) {

        int slow = nums[0];
        int fast = nums[0];

        // Phase 1: Find intersection point
        while (true) {

            slow = nums[slow];
            fast = nums[nums[fast]];

            if (slow == fast) {
                break;
            }
        }

        // Phase 2: Find duplicate number
        slow = nums[0];

        while (slow != fast) {

            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }

   
}