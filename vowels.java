public class vowels {
    public static void main(String[] args) {
        System.out.println("Main is started ");

        char ch ='a';

        switch(ch){
            case 'a': 
            case 'e':
            case 'i':
            case 'o':
            case 'u':
            System.out.println(ch +" is a vowel");
            break;
            default : if (ch>='a'&& ch<='z'){
                System.out.println(ch+ " is a consonant ");
            }
                else 
                {
                    System.out.println("invalid input .please enter a letter in lower case ");
                }
            
        }
    }
}
