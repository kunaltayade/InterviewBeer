class longestPalindrome {
    public String longestPalindrome(String s) {

        int max =0 ;
        String out = "" ;


        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j <= s.length(); j++) {
                String sub = s.substring(i, j); // substring from i to j-1
                StringBuilder sb = new StringBuilder(sub);
                String reversed = sb.reverse().toString();

                if (sub.equals(reversed)) {
                    if (sub.length() > max) {
                        max = sub.length();
                        out = sub;
                    }
                }
            }
        }

        return out;
    }
}