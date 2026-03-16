public class num_digit {
    public static void main(String[] args) {
        
        int num=1234;
        int count=0;
        while(num!=0){
            //System.out.println(num%10);
           // num=num/10;
            count=count+1;
        }
        System.out.println("Number of digit there in num variable:" +count);
    }
}
