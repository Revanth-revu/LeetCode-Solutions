class Solution {
    public boolean containsDuplicate(int[] nums) {

        Set<Integer> unique = new HashSet<>();

        for(int num : nums){
            if(unique.contains(num)) return true;
            unique.add(num);
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna