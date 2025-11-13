package com.example.dsa.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class ArrayEasy {

    /**
     * Finds two distinct indices whose values sum to the target.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  [2,7,5,6], target = 9
     * Output: [0,1]
     * </pre>
     *
     * @param nums input integer array
     * @param target target sum value
     * @return array of two indices whose values sum to target
     *
     * @pattern Brute Force / Nested Loops
     * @complexity
     * Time:  O(n²) — nested loops over all pairs
     * Space: O(1) — only constant extra variables
     */
    public static int[] twoSum(int[] nums, int target) {
        for(int i = 0;i<nums.length;i++){
            for(int j= i+1;j<nums.length;j++){
                if(nums[i]+nums[j]== target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[0];
    }

    /**
     * Finds two distinct indices whose values sum to the target using hash map.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  [2,7,11,15], target = 9
     * Output: [0,1]
     * </pre>
     *
     * @param a input integer array
     * @param t target sum value
     * @return array of two indices whose values sum to target
     *
     * @pattern Hash Map / Complement Search
     * @complexity
     * Time:  O(n) — single pass with O(1) map lookups
     * Space: O(n) — stores up to n key-value pairs in map
     */
    public static int[] betterTwoSum(int[] a, int t) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < a.length; i++) {
            int complement = t - a[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(a[i], i);
        }

        return new int[0]; // No valid pair found
    }



    /**
     * Removes duplicates from a sorted array in place.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  [1,1,2]
     * Output: [1,2,_] → returns 2
     * </pre>
     *
     * @param nums sorted integer array
     * @return count of unique elements after duplicates removed
     *
     * @pattern Two-Pointer / In-Place Deduplication
     * @complexity
     * Time:  O(n) — single pass through the array
     * Space: O(1) — modifies array in place, no extra storage
     */
    public int removeDuplicates(int[] nums) {
        int i = 0;
        for (int j = 1; j < nums.length; j++) {
            if (nums[i] != nums[j]) {
                i++;
                nums[i] = nums[j];
            }
        }
        return i + 1;
    }


    /**
     * Computes the running sum of the input array in place.
     * Each element becomes the sum of all elements before it, including itself.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  [1,2,3,4]
     * Output: [1,3,6,10]
     * </pre>
     *
     * @param nums input integer array
     * @return the same array transformed into its running sum
     *
     * @pattern Prefix Sum / In-Place Update
     * @complexity
     * Time:  O(n) — single pass through the array
     * Space: O(1) — in-place modification, no extra structures
     */
    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }
        return nums;
    }


    /**
     * Rearranges array so all even numbers appear before odd numbers.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  [3,1,2,4]
     * Output: [4,2,3,1]
     * </pre>
     *
     * @param nums input integer array
     * @return same array with even elements first, odd elements later
     *
     * @pattern Two-Pointer / In-Place Partition
     * @complexity
     * Time:  O(n) — single pass with swaps
     * Space: O(1) — in-place modification
     */
    public int[] sortArrayByParity(int[] nums) {
        int i = 0, j = nums.length - 1;
        while (i < j) {
            if (nums[i] % 2 == 0) {
                i++;
            } else {
                int temp = nums[j];
                nums[j--] = nums[i];
                nums[i] = temp;
            }
        }
        return nums;
    }



    /**
     * Shuffles array by interleaving first half with second half.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  [2,5,1,3,4,7], n = 3
     * Output: [2,3,5,4,1,7]
     * </pre>
     *
     * @param nums input array of length 2n
     * @param n midpoint index separating first and second halves
     * @return new array with shuffled elements [x1,y1,x2,y2,...,xn,yn]
     *
     * @pattern Index Mapping / Two-Pointer
     * @complexity
     * Time:  O(n) — iterates through first half once
     * Space: O(n) — creates new array of size 2n
     */
    public int[] shuffle(int[] nums, int n) {
        int[] shuffle = new int[nums.length];
        int i = 0;
        int j = n;
        int k = 0;
        while (i < n) {
            shuffle[k] = nums[i];
            k++;
            shuffle[k] = nums[j];
            k++;
            i++;
            j++;
        }
        return shuffle;
    }


    /**
     * Shuffles array by interleaving first half with second half using index mapping.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  [2,5,1,3,4,7], n = 3
     * Output: [2,3,5,4,1,7]
     * </pre>
     *
     * @param nums input array of length 2n
     * @param n midpoint index separating first and second halves
     * @return new array with shuffled elements [x1,y1,x2,y2,...,xn,yn]
     *
     * @pattern Index Mapping
     * @complexity
     * Time:  O(n) — single pass through half of array
     * Space: O(n) — new array of size 2n for result
     */
    public int[] betterShuffle(int[] nums, int n) {
        int[] shuffle = new int[nums.length];
        for (int i = 0; i < n; i++) {
            shuffle[i * 2] = nums[i];
            shuffle[i * 2 + 1] = nums[i + n];
        }
        return shuffle;
    }



    /**
     * Applies operations: doubles adjacent equal numbers and shifts zeros to end.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  [1,2,2,1,1,0]
     * Output: [1,4,2,0,0,0]
     * </pre>
     *
     * @param nums input integer array
     * @return modified array after operations and zero shifting
     *
     * @pattern Two-Pointer / In-Place Transformation
     * @complexity
     * Time:  O(n) — two linear passes through array
     * Space: O(1) — in-place modification, constant extra space
     */
    public int[] applyOperations(int[] nums) {
        int n = nums.length;

        // Step 1: Apply the operation rule
        for (int i = 0; i < n - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                nums[i] *= 2;
                nums[i + 1] = 0;
            }
        }

        // Step 2: Shift all non-zero elements to the front
        int pos = 0; // position to place the next non-zero number
        for (int i = 0; i < n; i++) {
            if (nums[i] != 0) {
                nums[pos++] = nums[i];
            }
        }

        // Step 3: Fill the remaining positions with zeros
        while (pos < n) {
            nums[pos++] = 0;
        }

        return nums;
    }



    /**
     * Finds intersection of two arrays using nested loops.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  [1,2,2,1], [2,2]
     * Output: [2]
     * </pre>
     *
     * @param nums1 first input integer array
     * @param nums2 second input integer array
     * @return array of unique elements appearing in both arrays
     *
     * @pattern Brute Force / Nested Loops
     * @complexity
     * Time:  O(n * m) — nested loops comparing all elements
     * Space: O(n) — list to store results
     */
    public int[] intersection(int[] nums1, int[] nums2) {
        // int[] final = new int[];
        List<Integer> list = new ArrayList<>();
        for (int k : nums1) {
            for (int i : nums2) {
                if (k == i && !list.contains(k)) {
                    list.add(k);
                }
            }
        }

        return list.stream().mapToInt(i -> i).toArray();
    }

    /**
     * Finds intersection of two arrays, returning unique elements in both.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  [1,2,2,1], [2,2]
     * Output: [2]
     * </pre>
     *
     * @param nums1 first input integer array
     * @param nums2 second input integer array
     * @return array of unique elements appearing in both arrays
     *
     * @pattern Hashing / Set-Based Lookup
     * @complexity
     * Time:  O(n + m) — where n and m are lengths of nums1 and nums2
     * Space: O(n + m) — additional space for two sets
     */
    public int[] intersectionBetter(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }

        Set<Integer> result = new HashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) {
                result.add(num);
            }
        }

        return result.stream().mapToInt(i -> i).toArray();
    }


    /**
     * Finds two indices (1-indexed) whose values sum to target using hash map.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  [2,7,11,15], target = 9
     * Output: [1,2]
     * </pre>
     *
     * @param numbers input integer array (sorted)
     * @param target target sum value
     * @return array of two 1-indexed positions whose values sum to target
     *
     * @pattern Hash Map / Complement Search
     * @complexity
     * Time:  O(n) — single pass with O(1) map lookups
     * Space: O(n) — stores up to n key-value pairs in map
     */
    public int[] twoSum2(int[] numbers, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < numbers.length; i++) {
            int complement = target - numbers[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement) + 1, i + 1}; // 1-indexed
            }

            map.put(numbers[i], i);
        }

        return new int[]{-1, -1}; // Should never happen per problem guarantee
    }

    /**
     * Finds all strings that are substrings of another string in the array.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  ["mass", "as", "hero", "superhero"]
     * Output: ["as", "hero"]
     * </pre>
     *
     * @param words array of strings
     * @return list of strings appearing as substrings in other words
     *
     * @pattern Brute Force / Nested Loops
     * @complexity
     * Time:  O(n² * m) — compares all pairs, substring check takes O(m)
     * Space: O(n) — HashSet and resulting list
     */
    public List<String> stringMatching(String[] words) {
        HashSet<String> set = new HashSet<>();
        for (String word : words) {
            for (String s : words) {
                if (word.contains(s) && !word.equals(s)) {
                    set.add(s);
                }
            }
        }
        // Convert Set to List before returning
        return new ArrayList<>(set);
    }


    /**
     * Finds all strings that are substrings of another string using sorted approach.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  ["mass", "as", "hero", "superhero"]
     * Output: ["as", "hero"]
     * </pre>
     *
     * @param words array of strings
     * @return list of strings appearing as substrings in other words
     *
     * @pattern Brute Force / Sorting Optimization
     * @complexity
     * Time:  O(n² * m) — sorting O(n log n) + substring checks O(n² * m)
     * Space: O(n) — additional space for sorting and result list
     */
    public List<String> stringMatching2(String[] words) {
        List<String> result = new ArrayList<>();

        // Sort by length — smaller words are more likely to be substrings
        Arrays.sort(words, Comparator.comparingInt(String::length));

        for (int i = 0; i < words.length; i++) {
            for (int j = i + 1; j < words.length; j++) {
                if (words[j].contains(words[i])) {
                    result.add(words[i]);
                    break; // Found once; no need to check more
                }
            }
        }

        return result;
    }

    /**
     * Merges two sorted arrays into nums1 in non-decreasing order.
     *
     * <p><b>Example:</b></p>
     * <pre>
     * Input:  nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
     * Output: [1,2,2,3,5,6]
     * </pre>
     *
     * @param nums1 first sorted array with extra space at end
     * @param m number of valid elements in nums1
     * @param nums2 second sorted array
     * @param n number of valid elements in nums2
     *
     * @pattern Two-Pointer / Merge from End
     * @complexity
     * Time:  O(m + n) — each element processed once
     * Space: O(1) — constant extra space for pointers
     */
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int k= m+n-1;
        int j = n-1;
        int i = m-1;
        while(i>=0 && j>=0){
            if(nums1[i]>nums2[j]){
                nums1[k--] = nums1[i--];
            }else{
                nums1[k--] = nums2[j--];
            }
        }
        while(j>=0){
            nums1[k--] = nums2[j--];
        }
    }
}