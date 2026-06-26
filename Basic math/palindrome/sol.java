class Sol {
    public static void main(String [] args){
        int num = -132222221;
        boolean res= isPalindrome(num);
        boolean res2= isPalindromeMath(num);

        System.out.println(res+ " "+ res2);
    }
    public static boolean isPalindrome(int num){
        num= Math.abs(num);
        char [] arr = String.valueOf(num).toCharArray(); // - sign also  added into char array
        int i=0; int  j=arr.length-1;
        while(i<j){
            if(arr[i]!=arr[j]){
             return false;
            }
            i++;j--;
        }
        return true;

    }

     public static boolean isPalindromeMath(int num){
        num= Math.abs(num);
        int n=num;
        int res=0;
        while(n!=0){
            res = res*10 + (n%10);
            n/=10;
        }

        return num==res;

    }
}