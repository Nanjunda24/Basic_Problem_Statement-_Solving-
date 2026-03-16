public class nestedif {
    
        public static void main(String[] args) {
            String usn="Nanjunda@gmail.com";
            String pwd="Nanjunda@2004";
    
    
        if(usn=="Nanjunda@gmail.com"){
            System.out.println("Use Name is correct ");
            if(pwd=="Nanjunda@2004"){
                System.out.println("Password is correct");
            }
            else{
                System.out.println("Password is  incorrect ");
            }
            System.out.println("Wel come to Home Page ");
        }
        else{
            System.out.println("Invalid user name ");
        }
        }
    }
    

