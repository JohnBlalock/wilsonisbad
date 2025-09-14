public class SigmaBalls {
    public static String intToBinaryNumber(int wille)
    {
        String returnValue = "";
        int smallWille = wille;
        while(smallWille != 1   )
        {

            if(smallWille%2 == 1) {
                returnValue = returnValue + "1";//adds binary value for smallest digit to reutrn value
            }
                else
                {
                    returnValue = returnValue +"0";
                }

        smallWille = smallWille/2;

        }

        return  returnValue;
    }
}
