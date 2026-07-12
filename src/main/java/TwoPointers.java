public class TwoPointers {

    /**
     * 344. Reverse String
     * <br/>
     * Write a function that reverses a string. The input string is given as an array of characters s.<br/>
     * You must do this by modifying the input array in-place with O(1) extra memory.<br/>
     * <br/>
     * Example 1:<br/>
     * Input: s = ["h","e","l","l","o"]<br/>
     * Output: ["o","l","l","e","h"]<br/>
     * <br/>
     * Example 2:<br/>
     * Input: s = ["H","a","n","n","a","h"]<br/>
     * Output: ["h","a","n","n","a","H"]<br/>
     * <br/>
     * Constraints:<br/>
     * 1 <= s.length <= 105<br/>
     * s[i] is a printable ascii character.<br/>
     */
    public static void reverse(char[] s) {
        char tmp;
        int rptr = s.length - 1;

        for (int lptr = 0; lptr < rptr; lptr++, rptr--) {
            tmp = s[lptr];
            s[lptr] = s[rptr];
            s[rptr] = tmp;
        }
    }

    public static void reverseLeetCode(char[] s) {
        for (int i = 0; i < s.length / 2; i++) {
            char temp = s[s.length - 1 - i];
            s[s.length - 1 - i] = s[i];
            s[i] = temp;
        }
    }

    /**
     * 125. Valid Palindrome</br>
     * A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.</br>
     * Given a string s, return true if it is a palindrome, or false otherwise.</br>
     * </br>
     * Example 1:</br>
     * Input: s = "A man, a plan, a canal: Panama"</br>
     * Output: true</br>
     * Explanation: "amanaplanacanalpanama" is a palindrome.</br>
     * </br>
     * Example 2:</br>
     * </br>
     * Input: s = "race a car"</br>
     * Output: false</br>
     * Explanation: "raceacar" is not a palindrome.</br>
     * Example 3:</br>
     * </br>
     * Input: s = " "</br>
     * Output: true</br>
     * Explanation: s is an empty string "" after removing non-alphanumeric characters.</br>
     * Since an empty string reads the same forward and backward, it is a palindrome.</br>
     * </br>
     * Constraints:</br>
     * 1 <= s.length <= 2 * 105</br>
     * s consists only of printable ASCII characters.</br>
     */
    public static boolean isPalindrome(String s) {
        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    private boolean isNumberOrLowerCaseLetter(char c) {
        return (c >= '0' && c <= '9') || (c >= 'a' && c <= 'z');
    }

    private boolean isUpperCaseLetter(char c) {
        return c >= 'A' && c <= 'Z';
    }

    private char toLowerCaseLetter(char c) {
        return (char) ((int) c + 32);
    }

    public boolean isPalindromeLeetCode(String s) {
        int left = 0, right = s.length() - 1;
        while (left <= right) {

            char leftChar = s.charAt(left);
            while (left < right && (!(isNumberOrLowerCaseLetter(leftChar) || isUpperCaseLetter(leftChar)))) {
                left++;
                leftChar = s.charAt(left);
            }
            if (left == right) return true;

            if (isUpperCaseLetter(leftChar)) {
                leftChar = toLowerCaseLetter(leftChar);
            }

            char rightChar = s.charAt(right);
            while (left < right && (!(isNumberOrLowerCaseLetter(rightChar) || isUpperCaseLetter(rightChar)))) {
                right--;
                rightChar = s.charAt(right);
            }
            if (left == right) return true;

            if (isUpperCaseLetter(rightChar)) {
                rightChar = toLowerCaseLetter(rightChar);
            }

            if (leftChar != rightChar) return false;
            left++;
            right--;
        }
        return true;
    }

    /**
     * 88. Merge Sorted Array <br/>
     * You are given two integer arrays nums1 and nums2, sorted in non-decreasing order, and two integers m and n, representing the number of elements in nums1 and nums2 respectively.<br/>
     * <br/>
     * Merge nums1 and nums2 into a single array sorted in non-decreasing order.<br/>
     * <br/>
     * The final sorted array should not be returned by the function, but instead be stored inside the array nums1.<br/>
     * To accommodate this, nums1 has a length of m + n, where the first m elements denote the elements that should be merged, and the last n elements are set to 0 and should be ignored.<br/>
     * nums2 has a length of n.<br/>
     * <br/>
     * Example 1:<br/>
     * <br/>
     * Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3<br/>
     * Output: [1,2,2,3,5,6]<br/>
     * Explanation: The arrays we are merging are [1,2,3] and [2,5,6].<br/>
     * The result of the merge is [1,2,2,3,5,6] with the underlined elements coming from nums1.<br/>
     * Example 2:<br/>
     * <br/>
     * Input: nums1 = [1], m = 1, nums2 = [], n = 0<br/>
     * Output: [1]<br/>
     * Explanation: The arrays we are merging are [1] and [].<br/>
     * The result of the merge is [1].<br/>
     * Example 3:<br/>
     * <br/>
     * Input: nums1 = [0], m = 0, nums2 = [1], n = 1<br/>
     * Output: [1]<br/>
     * Explanation: The arrays we are merging are [] and [1].<br/>
     * The result of the merge is [1].<br/>
     * Note that because m = 0, there are no elements in nums1. The 0 is only there to ensure the merge result can fit in nums1.<br/>
     * <br/>
     * Constraints:<br/>
     * <br/>
     * nums1.length == m + n<br/>
     * nums2.length == n<br/>
     * 0 <= m, n <= 200<br/>
     * 1 <= m + n <= 200<br/>
     * -109 <= nums1[i], nums2[j] <= 109<br/>
     */
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;
        int p2 = n - 1;
        int p3 = m + n - 1;

        while (p1 >= 0 && p2 >= 0) {
            if (nums1[p1] > nums2[p2]) {
                nums1[p3--] = nums1[p1--];
            } else {
                nums1[p3--] = nums2[p2--];
            }
        }

        while (p2 >= 0) {
            nums1[p3--] = nums2[p2--];
        }
    }
}
