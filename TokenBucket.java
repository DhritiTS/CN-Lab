import java.util.*;
public class TokenBucket {
    public static void main(String[] args) throws InterruptedException{
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of tokens");
        int n=sc.nextInt();
        System.out.println("Enter the token generation rate");
        int rate=sc.nextInt();
        System.out.println("Enter the bucket capacity");
        int cap=sc.nextInt();
        int[] pack=new int[n];
        System.out.println("Enter the packet data");
        for(int i=0;i<n;i++){
            pack[i]=sc.nextInt();
        }
        int count=0,token=0;
        while(true){
            Thread.sleep(1000);
            if(token+rate<=cap){
                token+=rate;
            }else{
                token=cap;
            }
            for(int i=0;i<n;i++){
                if(pack[i]!=0 && pack[i]<=token){
                    token-=pack[i];
                    System.out.println((i+1)+"packet sent,tokens left is "+token);
                    pack[i]=0;
                    count++;
                }
            }
            if(count==n) break;
            System.out.println("waiting...tokens available are "+token);
        }
        sc.close();
    }
}
