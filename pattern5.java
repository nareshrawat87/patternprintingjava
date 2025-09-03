public class pattern5 {
    public static void main(String[] args) {
        int n=5;
        int nsp=0;
        int nst=5;
        int row=0;
        while(row<n){
            //pehle space
            for(int csp=0;csp<nsp;csp++){
                System.out.print("  ");
            }
            // stars
            for(int cst=0;cst<nst;cst++){
                System.out.print("* ");
            }
         
        
             System.out.println();
             nsp++;
             nst--;
             row++;
        }
    
}
}