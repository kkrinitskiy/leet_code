
public class TwoPointers {

    /**
     * 344. Reverse String
     * <br/>
     * Write a function that reverses a string. The input string is given as an array of characters s.<br/>
     * You must do this by modifying the input array in-place with O(1) extra memory.<br/>
     *<br/>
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
    public static void reverse(char[] s){
        char tmp;
        int rptr = s.length - 1;

        for (int lptr = 0; lptr < rptr; lptr++, rptr--){
            tmp = s[lptr];
            s[lptr] = s[rptr];
            s[rptr] = tmp;
        }
    }

    public static void reverseLeetCode(char[] s){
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
     *</br>
     * Input: s = "race a car"</br>
     * Output: false</br>
     * Explanation: "raceacar" is not a palindrome.</br>
     * Example 3:</br>
     *</br>
     * Input: s = " "</br>
     * Output: true</br>
     * Explanation: s is an empty string "" after removing non-alphanumeric characters.</br>
     * Since an empty string reads the same forward and backward, it is a palindrome.</br>
     *</br>
     * Constraints:</br>
     * 1 <= s.length <= 2 * 105</br>
     * s consists only of printable ASCII characters.</br>
     */
    public static boolean isPalindrome(String s){
        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        for (int i = 0; i < s.length() / 2; i++) {
            if(s.charAt(i) != s.charAt(s.length() - 1 - i)){
                return false;
            }
        }
        return true;
    }

    private boolean isNumberOrLowerCaseLetter(char c){
        return(c>='0' && c<='9') || (c>='a' && c<='z');
    }

    private boolean isUpperCaseLetter(char c){
        return c>='A' && c<='Z';
    }

    private char toLowerCaseLetter(char c){
        return (char)((int)c + 32);
    }

    public boolean isPalindromeLeetCode(String s) {
        int left = 0, right = s.length()-1;
        while(left <= right){

            char leftChar = s.charAt(left);
            while(left < right && (!(isNumberOrLowerCaseLetter(leftChar) || isUpperCaseLetter(leftChar)))){
                left++;
                leftChar = s.charAt(left);
            }
            if(left == right) return true;

            if(isUpperCaseLetter(leftChar)){
                leftChar = toLowerCaseLetter(leftChar);
            }

            char rightChar = s.charAt(right);
            while(left<right && (!(isNumberOrLowerCaseLetter(rightChar) || isUpperCaseLetter(rightChar)))){
                right--;
                rightChar = s.charAt(right);
            }
            if(left == right) return true;

            if(isUpperCaseLetter(rightChar)){
                rightChar = toLowerCaseLetter(rightChar);
            }

            if(leftChar != rightChar) return false;
            left++;
            right--;
        }
        return true;
    }

}
