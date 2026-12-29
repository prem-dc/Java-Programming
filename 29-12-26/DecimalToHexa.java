public class DecimalToHexa{
    public static void main(String[] args){
        int deci=10;
        String hexa="";
        while(deci>0){
            int remainder = deci%16;
            if(remainder>9){
                hexa=(char)(remainder-10 +'A')+hexa;
            }else{
                hexa=remainder+hexa;
            }
            deci/=16;
        }
        System.out.println(hexa);
    }
}