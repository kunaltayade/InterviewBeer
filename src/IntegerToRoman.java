import java.util.LinkedHashMap;
import java.util.Map;

class IntegerToRoman {
    public String intToRoman(int num) {
        Map<Integer, String> map = new LinkedHashMap<>();
        map.put(1000, "M");
        map.put(900,  "CM");
        map.put(500,  "D");
        map.put(400,  "CD");
        map.put(100,  "C");
        map.put(90,   "XC");
        map.put(50,   "L");
        map.put(40,   "XL");
        map.put(10,   "X");
        map.put(9,    "IX");
        map.put(5,    "V");
        map.put(4,    "IV");
        map.put(1,    "I");

        StringBuilder result = new StringBuilder();

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            while (num >= entry.getKey()) {
                result.append(entry.getValue());
                num -= entry.getKey();
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        IntegerToRoman sol = new IntegerToRoman();
       // System.out.println("1994 -> " + sol.intToRoman(1994)); // Output: MCMXCIV
        System.out.println("58 -> " + sol.intToRoman(58));     // Output: LVIII
    }
}
