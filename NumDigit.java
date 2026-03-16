//write a java program to print 


public class NumDigit {
    public static void main(String[] args) {
        int num=1234;
        while(num!=0)
        {
            System.out.println(num%10);
            num=num/10;
        }
    }
}
