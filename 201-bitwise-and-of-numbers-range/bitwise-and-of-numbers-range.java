class Solution {
    public int rangeBitwiseAnd(int left, int right) {
         int shifts = 0;
        // Shift right until both numbers match (finding the common prefix)
        while (left < right) {
            left >>= 1;
            right >>= 1;
            shifts++;
        }
        // Restore the common prefix to its original bit positions
        return left << shifts;
    }
}