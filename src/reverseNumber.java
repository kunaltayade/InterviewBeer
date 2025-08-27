public class reverseNumber {

    public int reverse(int x) {



        int remainder = 0 ;
        int reverse = 0 ;

        while(x != 0)
        {
            remainder = x%10 ;
            reverse = reverse*10 + remainder ;

            x =x/10 ;

        }
        if(reverse > Integer.MAX_VALUE) return 0 ;

        return reverse ;

    }
}
