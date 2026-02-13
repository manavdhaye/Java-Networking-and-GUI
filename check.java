public class check
{
    public static boolean check_symbol(String exp)
    {
        int i=0;
        String symbol="-+*./";
        for(i=0;i<5;i++)
        {
            System.out.println("mmm "+symbol.charAt(i)+"iiii : "+exp.charAt((exp.length())-1));
            if(symbol.charAt(i)==(exp.charAt(exp.length()-1)))
            {
                System.out.println("mmm");
                return false;
            }
        }
        return true;
    }
public static void main(String[] args) {
    boolean t=check_symbol("12345/");
    System.out.println("check "+t);
}

}