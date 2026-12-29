public class HexaToBinary1{
    public static void main(String[] args){
        String[] c={"0000","0001","0010","0011","0100","0101","0110","0111","1000","1001","1010","1011","1100","1101","1110","1111"};
        String hexa="55";
        String bin="";
        for(int i=0;i<hexa.length();i++){
            char ch=hexa.charAt(i);
            int digit;
            if(ch>='0'&&ch<='9'){
                digit=ch-'0';
            }else{
                digit=ch-'A'+10;
            }
            bin=bin+c[digit];
        }
        System.out.println(bin);
    }
}