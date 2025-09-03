public class pattern4 {
    public static void main(String[] args) {
         int n=5;
        int nsp=n-1;
        int nst=1;
        int row=0;
        while(row<n){
            // space
            for(int csp=0;csp<nsp;csp++){
                 System.out.print("  ");
            }

           // stars
            for(int cst=0;cst<nst;cst++){
                System.out.print(" *");
            }
           
        row++;
        System.out.println();
        nst++;
        nsp--;
       
    }
}
}
