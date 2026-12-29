public class DecimalToBinary{
    public static void main(String[] args){
        int deci=10;
        String bin="";
        while(deci>0){
            int remainder = deci%2;
            bin=remainder+bin;
            deci/=2;
        }
        System.out.println(bin);
    }
}