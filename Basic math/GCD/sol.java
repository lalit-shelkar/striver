class Sol{


    private static int gcd(int n1,int n2){
        int small= n1<n2?n1:n2;
        int gcd=1;
        for(int i=2;i<=small;i++){   //small number can be gcd 
            if(n1%i== 0 && n2%i==0){
                gcd=i;
            }
        }

        return gcd;
    }


    //  private static int gcdOptimal(int n1,int n2){   //wrong eucledian approch only once u change numbers still tc O(n)
    //     int small= n1<n2?n1:n2;
    //     int large =  n1>n2?n1:n2;
    //     int newSmall = large%small; 
    //     if (newSmall==0) return small;
        
    //     int gcd=1;
    //     for(int i=2;i<=newSmall;i++){   //small number can be gcd 
    //         if(newSmall%i== 0 && small%i==0){
    //             gcd=i;
    //         }
    //     }

    //     return gcd;
    // }

    private static int gcdOptimalRecursive(int n1,int n2){
        
    //     if(n1==0) return n2;
    //     if(n2==0) return n1;
    //    if (n1<n2)
    //     return gcdOptimal(n1, n2%n1);
    //    else 
    //     return gcdOptimal(n1%n2, n2);
            if (n2==0) return n1;
            return gcdOptimalRecursive(n2, n1%n2);
    }
     private static int gcdOptimal(int n1,int n2){
        
        while(n2!=0){
            int temp=n2;
            n2=n1%n2;
            n1=temp;
        }
        return  n1;
    }

    public static void main(String [] args){
        int n1=10;
        int n2=15;
        int res = gcd(n1,n2);
        int resOpt = gcdOptimal(n1,n2);

        System.out.println("gcd of "+ n1 + " and "+ n2 + " is "+ res + " gcdOpt -->" + resOpt);
    }
}