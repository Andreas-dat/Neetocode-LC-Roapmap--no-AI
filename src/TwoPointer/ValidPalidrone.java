package TwoPointer;

public class ValidPalidrone {
    public boolean isPalidrome(String s) {

        s = s.replaceAll("[^a-zA-Z0-9]", "");
        s = s.toLowerCase();
        if(s.length() <= 1) {
            return true;
        }
        int start = 0;
        int end = s.length() - 1;

        while(s.charAt(start) == s.charAt(end) && start <= end) {
            start++;
            end--;
        }
        return start > end;



    }
}
