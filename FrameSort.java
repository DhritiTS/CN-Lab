import java.util.*;

class Frames{
    int data,frameNo;
}

class FrameSort{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        Random r=new Random();
        System.out.println("Enter the number of frames");
        int n=sc.nextInt();
        Frames[] frames=new Frames[n];
        System.out.println("Enter the frame data");
        for(int i=0;i<n;i++){
            frames[i]=new Frames();
            frames[i].data=sc.nextInt();
            frames[i].frameNo=r.nextInt(n);
        }
        System.out.println("Frames before sorting");
        display(frames);
        sort(frames,n);
        System.out.println("Frames after sorting");
        display(frames);
        sc.close();
    }
    private static void display(Frames[] frames){
        System.out.println("Data \t Frame Number");
        for(Frames f:frames){
            System.out.println(f.data+"\t"+f.frameNo);
        }
        System.out.println();
    }
    private static void sort(Frames[] frames,int n){
        for(int i=0;i<n-1;i++){
            boolean swap=false;
            for(int j=0;j<n-i-1;j++){
                if(frames[j].frameNo>frames[j+1].frameNo){
                    swap=true;
                    Frames temp=frames[j];
                    frames[j]=frames[j+1];
                    frames[j+1]=temp;
                }
            }
            if(!swap){
                break;
            }
        }
    }

}