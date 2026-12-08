//  Recurssive Approach

class Solution {
    public int[] sortArray(int[] nums) {

        ArrayList<Integer> arr = new ArrayList<>();

        for (int num : nums) {
            arr.add(num);
        }

        sort(arr);

        for (int i = 0; i < arr.size(); i++) {
            nums[i] = arr.get(i);
        }

        return nums;
    }

    private void sort(ArrayList<Integer> v) {

        // Base condition
        if (v.size() <= 1)
            return;

        // Remove last element
        int temp = v.get(v.size() - 1);
        v.remove(v.size() - 1);

        // Recursive call
        sort(v);

        // Insert at correct position
        insert(v, temp);
    }

    private void insert(ArrayList<Integer> v, int temp) {

        // Base condition
        if (v.size() == 0 || v.get(v.size() - 1) <= temp) {
            v.add(temp);
            return;
        }

        // Remove last element
        int val = v.remove(v.size() - 1);

        // Recursive call
        insert(v, temp);

        // Put the removed element back
        v.add(val);
    }
}    //O(n^2)
