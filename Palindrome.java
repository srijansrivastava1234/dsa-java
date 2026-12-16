public class Palindrome {
    public boolean isPalindrome(String s){
        if(s==null){
            return false;
        }
        int left = 0;
        int right = s.length()-1;

        while(left<right){
            while(left<right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            while(left<right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }
            if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

public void main(String[] args) {
        String s = null;

        System.out.println("Panama -> " + isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println("race a car -> " + isPalindrome("race a car"));
        System.out.println(".,! -> " + isPalindrome(".,!"));
        System.out.println("empty -> " + isPalindrome(""));
        System.out.println("null -> " + isPalindrome(null));

    }
}

