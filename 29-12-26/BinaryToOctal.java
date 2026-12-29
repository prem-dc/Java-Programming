
public class BinaryToOctal {
    public static void main(String[] args) {

        String binary = "101101";

        int decimal = 0;

        for (int i = 0; i < binary.length(); i++) {

            int digit = binary.charAt(i) - '0';

            decimal = decimal * 2 + digit;
        }

        String octal = "";

        while (decimal > 0) {

            int remainder = decimal % 8;

            octal = remainder + octal;

            decimal = decimal / 8;
        }

        System.out.println("Octal: " + octal);
    }
}
