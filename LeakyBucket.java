import java.util.*;
public class LeakyBucket {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of packets: ");
        int n=sc.nextInt();
        System.out.println("Enter the bucket capacity ");
        int cap=sc.nextInt();
        int[] pack=new int[n];
        System.out.println("Enter the output rate");
        int out=sc.nextInt();
        System.out.println("Enter the packets ");
        for(int i=0;i<n;i++){
            pack[i]=sc.nextInt();
        }
        int filled=0;// don't forget this...
        for(int p:pack){
            if(filled+p>cap){
                System.out.println("Bucket capacity exceeded");
                continue;
            }else{
                filled=filled+p;
                if(filled!=0){
                    if(filled<=out){
                        System.out.println("Data sent is : "+filled);
                        filled=0;
                    }else{
                        System.out.println("Data sent is : "+out);
                        filled=filled-out;
                    }
                }
            }
        }
        sc.close();
    }
}
