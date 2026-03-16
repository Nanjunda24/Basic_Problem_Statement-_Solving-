public class grading_System {
   public static void main(String[] args) {
    System.out.println("Main is started  ..");

    int marks=65;

    if(marks>=90 && marks<=100){
        System.out.println("Congratulation you got A+ Grade ");
    }
    else if(marks>80 && marks<=90){
        System.out.println("Congratualation you got B Grade ");
    }
    else if(marks>70 && marks<=80){
        System.out.println("Conngratualtion you got B Grade ");
    }
    else if(marks>60 && marks<=70){
        System.out.println("Congratuiualtion you got C grade ");
    }
    else if(marks>50 && marks<=60){
        System.out.println("You got D Grade ");
    }
    else if (marks<=50 ){
        System.out.println("You are failrd in the exam ");
    }
    else {
        System.out.println("Give a correct number ");
    }
    System.out.println("Main is ended");

   } 
}
