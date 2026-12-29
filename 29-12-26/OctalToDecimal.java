public class OctalToDecimal{
    public static void main(String[] args){
        int oct=55;
        int deci=0,power=1,digit=0;
        while(oct>0){
            digit = oct%10;
            deci+=digit*power;
            power*=8;
            oct/=10;
            
        }
        System.out.println(deci);
    }
}