public class Solution {

    public Solution() {}

    public String everyOtherChar(String str) {
        String result="";
        for (int i=0; i<str.length(); i=i+2)
            if (str.charAt(i)!=' ')
                result+=str.substring(i,i+1);
        return result;
    }

    public int halvingSteps(int num) {
        if (num<=1)
            return 0;
        int n=1;
        while (num/2>1) {
            num/=2;
            n++;
        }
        return n;
    }

    public double factorial(int num) {
        if (num==0)
            return 1;
        double result=1;
        for (int n=1; n<=num; n++)
            result*=n;
        return result;
    }

    public String rightTriangle(int rows, String symbol) {
        String result="";
        for (int r=1; r<=rows; r++){
            for (int c=1; c<=r; c++){
                result+=symbol;
            }
            result+="\n";
        }
        return result;
    }

}
