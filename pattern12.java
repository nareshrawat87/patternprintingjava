public class pattern12 {
    public static void main(String[] args) {
        int n=5;
        int nst=1;
        int nsp=n-1;
        int row=0;
        while(row<2*n-1){
            for(int csp=0;csp<nsp;csp++){
                System.out.print("  ");
            }
            for(int cst=0;cst<nst;cst++){
                System.out.print("* ");
            }
            row++;
            System.out.println();
            if(row<=(2*n-1)/2){
                nst++;
                nsp--;
            }
            else{
                nsp++;
                nst--;
            }

        }
    }
    
}
