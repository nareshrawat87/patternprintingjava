public class pattern11 {
     public static void main(String[] args) {
         int n=5;
        int nst=1;
        int nsp=4;
        int row=0;
        while(row<n){
            //
            for(int csp=0;csp<nsp;csp++){
                System.out.print("  ");
            }
            for(int cst=0;cst<nst;cst++){
            System.out.print("* ");
            if(cst!=nst-1){
                 System.out.print("! ");

            }
           
            }
            System.out.println();
            nsp--;
            nst++;
            row++;
        }
     }
        
    
}
