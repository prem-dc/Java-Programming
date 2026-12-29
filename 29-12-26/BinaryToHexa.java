
public class BinaryToHexa {
    public static void main(String[] args) {

        String binary = "101101";

        int decimal = 0;

        for (int i = 0; i < binary.length(); i++) {
            int digit = binary.charAt(i) - '0';
            decimal = decimal * 2 + digit;
        }
        String hexa = "";
        while (decimal > 0) {
            int remainder = decimal % 16;
            if(remainder>9){
                hexa=(char)(remainder-10+'A')+hexa;
            }else{
                hexa=remainder+hexa;
            }
            decimal = decimal / 16;
        }

        System.out.println("Hexadecimal: " + hexa);
    }
}
