public class pattern3 {
        public static void main(String[] args) {
             int n=5;
    int nst=5;
    int row=0;
    while (row < n){
        for(int cst=0;cst<nst;cst++){
            System.out.print("& ");
        }
        System.out.println();
        nst--;
        row++;
        }
    
}
}