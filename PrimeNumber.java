public class PrimeNumber{
    public static void main (String args[])
    {
        int num = 11;
        boolean prime = true;

        if(num<=1)
        {
            prime = false;
        }
        for(int i=2; i<=num%i ; i++)
        {
            if(num%i==0)
            {
                prime = false;
                break;
            }
        }
        if(prime)
        {
            System.out.println(true);
        }
        else
        {
            System.out.println(false);
        }
    }
}