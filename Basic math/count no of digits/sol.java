
 class sol {
    
    public static int countDigits(int n) {
      
        int cnt = 0;
        if (n==0) return 1;
       
        while (n !=0) {
         cnt++;
         n /= 10;
        }
        return cnt;
    }

    public static int countDigitsOpt(int n) {
      
        if (n==0) return 1;
        return (int)(Math.log10(Math.abs(n)))+1;
    }

    public static void main(String[] args) {
        int N = 329823;
        System.out.println("N: " + N);
        int digits = countDigits(N);
        int digitsOpt = countDigitsOpt(N);
        System.out.println("Number of Digits in N: " + digits);
    }
}

                                