public class NumberToBinary {
    public static void main(String[] args) {
        int number = 23; // Example number
        String binary = convertToBinary(number);
        System.out.println("Binary of " + number + " is: " + binary);
    }

    public static String convertToBinary(int num) {
        if (num == 0) return "0";

        StringBuilder binary = new StringBuilder();

        while (num > 0) {
            int remainder = num % 2;
            binary.insert(0, remainder); // prepend the bit
            num = num / 2;
        }

        return binary.toString();
    }
}
