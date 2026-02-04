import java.util.*;
class CRC{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("At Sender side");

        System.out.println("Enter the message");
        String msg=sc.nextLine();
        System.out.println("Ener the generator");
        String generator=sc.nextLine();
        
        int[] data=new int[msg.length()+generator.length()-1];
        int[] divisor = new int[generator.length()];
        
        for(int i=0;i<msg.length();i++){
            data[i]=Integer.parseInt(msg.charAt(i)+"");
        }
        for(int i=0;i<generator.length();i++){
            divisor[i]=Integer.parseInt(generator.charAt(i)+"");
        }
        
        // crc calculation 
        for(int i=0;i<msg.length();i++){
            if(data[i]==1){
                for(int j=0;j<divisor.length;j++){
                    data[i+j]^=divisor[j];
                }
            }
        }
        for(int i=0;i<msg.length();i++){
            data[i]=Integer.parseInt(msg.charAt(i)+"");
        }
        
        System.out.println("The checksum is: ");
        for(int i=0;i<data.length;i++){
            System.out.print(data[i]);
        }
        System.out.println();

        System.out.println("At receivers Side");
        System.out.println("Enter checksum");
        msg=sc.nextLine();
        System.out.println("Enter generator");
        generator=sc.nextLine();
        
        data=new int[msg.length()+generator.length()-1];
        divisor=new int[generator.length()];
        
        for(int i=0;i<msg.length();i++){
            data[i]=Integer.parseInt(msg.charAt(i)+"");
        }
        for(int i=0;i<generator.length();i++){
            divisor[i]=Integer.parseInt(generator.charAt(i)+"");
        }
        
        for(int i=0;i<msg.length();i++){
            if(data[i]==1){
                for(int j=0;j<divisor.length;j++){
                    data[i+j]^=divisor[j];
                }
            }
        }
        
        boolean valid=true;
        for(int i=0;i<data.length;i++){
            if(data[i]==1){
                valid=false;
                break;
            }
        }
        if(valid) System.out.println("valid datastream");
        else System.out.println("valid datastream");
        sc.close();
    }
}