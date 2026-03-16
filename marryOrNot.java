public class marryOrNot {
    public static void main(String[] args) {
        
        String gender="Male";

        int age = 21;

        if (gender=="Male"){
            if(age>=21){
                System.out.println("You are eligible to marry ");
            }
            else {
                System.out.println("Wait till 21 ");
            }
            
        }
        else if(gender=="female"){
            if(age>=18){
                System.out.println("You are eligible to marry");
            }
            else {
                System.out.println("Wait  till 18");
            }
        }
        else {
            System.out.println("Please enter the valid gender");
        }
        }
    }

