import java.util.Scanner;
class Solution {
    public int lengthOfLastWord(String s) {
        Scanner scnr = new Scanner(s);
        String currentToken = "";
        while(scnr.hasNext()){
            currentToken = scnr.next();
        }
        return currentToken.length();
    }
}
