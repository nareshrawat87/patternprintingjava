import java.util.ArrayList;
public class rainwater {
    public static void main(String args[]){
        int arr[]={0,1,0,2,1,0,1,3,2,1,2,1};
        int trapwater=sol(arr);  
        System.out.print(trapwater);      
        sol(arr);
    }
    public static int sol(int arr[]){
        int trapwater=0;
        for(int i=0;i<arr.length;i++){
            int lmax=0;
            int rmax=0;
            for(int j=0;j<=i;j++){
                lmax=Math.max(lmax ,arr[j]); 
            }
            for(int j=i;j<arr.length;j++){
                rmax=Math.max(rmax,arr[j]);
            }
            trapwater+=Math.min(rmax,lmax)-arr[i];
            




        }return trapwater;
    
    }
    
    
    
}
