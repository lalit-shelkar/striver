class  sol{
    public static void main(String[] args) {
        int num = 12345;
        int reversedNum = reverseNumber(num);
        System.out.println("Reversed Number: " + reversedNum);
    }

    public static int reverseNumber(int n) {
        // problem with this approach is string operations are slower , need extra memory
        //yet not handling neg we can handle
        if (n==0) return 0;
        String res = "";
        while(n!=0){
            res= n%10 + res;
            n/=10;
        }
        return Integer.parseInt(res);
    }

     public static int reverseNumberMath(int n) {
      
        // neat and clean
        if (n==0) return 0;
        // modulo handles neg as well
        int res=0;
        while(n!=0){
            if(res > Integer.MAX_VALUE/10 || res < Integer.MIN_VALUE/10){
                System.out.println("overflow occured");
                //return -1;
            }
            res= res*10 + (n%10);
            n/=10;
        }
        return res;
    }


}