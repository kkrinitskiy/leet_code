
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
    public static void reverseMySolution(char[] s){
        char tmp;
        int rptr = s.length - 1;

        for (int lptr = 0; lptr < rptr; lptr++, rptr--){
            tmp = s[lptr];
            s[lptr] = s[rptr];
            s[rptr] = tmp;
        }
    }

    public static void reverseBetterSolution(char[] s){
        for (int i = 0; i < s.length / 2; i++) {
            char temp = s[s.length - 1 - i];
            s[s.length - 1 - i] = s[i];
            s[i] = temp;
        }
    }
}
