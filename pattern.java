public class pattern{
    public static void main(String args[]){
        int n=5;
        int nst=5;
        int nsp=0;
        int row=0;
        while(row<n){
            // space
            for(int csp=0;csp<nsp;csp++){
                System.out.print("  ");
            }
            // star
            for(int cst=0;cst<nst;cst++){
                System.out.print("*");
            }
            System.out.println();
            nsp+=2;
            nst--;
            row++;
        }
       
        

        

    }
}