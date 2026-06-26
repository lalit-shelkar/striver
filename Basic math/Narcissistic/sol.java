class sol{

    private static boolean amstr(int n){
        int length = 0;
        int sum=0;
        int n1=n;
        int dup=n;

        // while(n!=0){
        //     length++;
        //     n/=10;
        // }

        length = (int)Math.log10(n)+1;
        while(n1!=0){
            sum+=(int)Math.pow((n1%10),length);
            n1/=10;
        }

        return dup==sum;
    }
    public static void main(String[] args){
        int num=153;
        boolean isAmstrong = amstr(num);
        System.out.println(isAmstrong);
    }
}