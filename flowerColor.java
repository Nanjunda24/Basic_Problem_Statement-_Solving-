public class flowerColor {
    public static void main(String[] args) {
        System.out.println("Main is stareted" );

        String color="green";

        switch(color){
            case "black": System.out.println("Color is black");
            break;
            case "pink" : System.out.println("color is Pink");
            break;
            case "green": System.out.println("Color is Green");
            break;
            case "white" : System.out.println("Color is  White ");
            break;
            case "yellow" : System.out.println("Color is yellow ");
            break;
            default: System.out.println("Given color is not found");
        }
        System.out.println("Main is Ended");
    }
}