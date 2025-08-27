public class BinaryAddition {

    public static String addBinary(String a, String b) {
        StringBuilder result = new StringBuilder();

        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        while (i >= 0 || j >= 0 || carry != 0) {
            int bitA = 0;
            int bitB = 0;

            if (i >= 0) {
                bitA = a.charAt(i) - '0';
                i--;
            }

            if (j >= 0) {
                bitB = b.charAt(j) - '0';
                j--;
            }

            int sum = bitA + bitB + carry;
            if (sum == 0) {
                result.append('0');
                carry = 0;
            } else if (sum == 1) {
                result.append('1');
                carry = 0;
            } else if (sum == 2) {
                result.append('0');
                carry = 1;
            } else if (sum == 3) {
                result.append('1');
                carry = 1;
            }
        }

        // Reverse the result and return
        return result.reverse().toString();
    }

    public static void main(String[] args) {
        String binary1 = "1011";
        String binary2 = "1101";
        String sum = addBinary(binary1, binary2);
        System.out.println("Sum: " + sum);  // Output: 11000
    }
}
