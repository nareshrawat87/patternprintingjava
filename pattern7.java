public class pattern7 {
    public static void main(String[] args) {
        int n=5;
        int row=0;
        int nsp=n-2;
        while(row<n){
            // mtlb first row ki baat ho rahi
            
            if(row==0||row==n-1){
                for(int cst=0;cst<n;cst++){
                    System.out.print("* ");

                }
                
                
            }else{
                System.out.print("* ");

                // 2nd row se 2nd last row tak ki baat 

                for(int csp=0;csp<nsp;csp++){
                    System.out.print("  ");
                }
                System.out.print("* ");
                
            }
            System.out.println();
            row++;
        }

    }
    
}
