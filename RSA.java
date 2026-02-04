import java.io.*;
import java.math.*;
import java.nio.charset.*;
import java.util.*;
public class RSA {
    private BigInteger p,q,n,phi,e,d;
    private Random r;
    RSA(){
        r=new Random();
        p=BigInteger.probablePrime(1024, r);
        q=BigInteger.probablePrime(1024, r);
        n=p.multiply(q);
        phi=p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
        e=BigInteger.probablePrime(512, r);
        while(phi.gcd(e).compareTo(BigInteger.ONE)>0 && e.compareTo(phi)<0 ){
            e=e.add(BigInteger.ONE);
        }
        System.out.println("public key is "+e);
        d=e.modInverse(phi);
        System.out.println("private key is "+d);
    }
    public static void main(String[] args) throws IOException{
        RSA rsa=new RSA();
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter the plain text");
        String testString=br.readLine();
        System.out.println("The string to be encrypted is "+testString);
        System.out.println("The string in bytes is: "+bytesToString(testString.getBytes()));
        byte[] encrypted=rsa.encrypt(testString.getBytes());
        byte[] decrypted=rsa.decrypt(encrypted);
        System.out.println("The string to be decryted is "+bytesToString(decrypted));
        System.out.println("the decrypted string is "+new String(decrypted,StandardCharsets.UTF_8));
    }
    private static String bytesToString(byte[] encrypted){
        StringBuilder res=new StringBuilder();
        for(byte b:encrypted){
            res.append(Byte.toString(b));
        }
        return res.toString();
    }
    private byte[] encrypt(byte[] msg){
        return (new BigInteger(msg)).modPow(e,n).toByteArray();
    }
    private byte[] decrypt(byte[] msg){
        return (new BigInteger(msg)).modPow(d,n).toByteArray();
    }
}
