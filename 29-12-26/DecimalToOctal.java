public class DecimalToOctal{
    public static void main(String[] args){
        int deci=45;
        String oct="";
        while(deci>0){
            int remainder = deci%8;
            oct=remainder+oct;
            deci/=8;
        }
        System.out.println(oct);
    }
}