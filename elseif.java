public class elseif {
 public static void main(String[] args) {
    System.out.println("Main is stareted ..");

    int a=200;
    int b=300;
    int c=100;

    if(a>b && a>c){
        System.out.println("a is a  greater number :" +a);
    }
    else if (b>a&& b>c) {
        System.out.println("b is the greater number :" +b);
    }
    else if(c>b &&c>a){
        System.out.println(" c is the greater number :" +c);
    }
    else 
    {
        System.out.println("Given number is wrong");
    }
 }   
}
