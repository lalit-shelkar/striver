 class sol {
    private static void printDiv(int num){
        for(int i=1;i<=num/2;i++){
            if(num%i==0){
                System.out.println(i);
            }
        }
        System.out.println(num);
    }
      private static void printDivOpt(int num){
        for(int i=1;i*i<=num;i++){
            if(num%i==0){
                System.out.println(i);
                if(i!=num/i){
                    System.out.println(num/i);

                }
            }
        }
        System.out.println(num);
    }
    
    
    public static void main(String[] args) {
        int num=15;
        printDiv(num);
    }
}
