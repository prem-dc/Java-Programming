public class OctalToBinary1{
    public static void main(String[] args){
        String[] c={"000","001","010","011","100","101","110","111"};
        int oct=22;
        String bin="";
        while(oct>0){
            int r=oct%10;
            bin=c[r]+bin;
            oct/=10;
        }
        System.out.println(bin);
    }
}