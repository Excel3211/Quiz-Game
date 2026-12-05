import java.util.Scanner;
public class QuizGame {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int[] answers={3,1,2,4,3};
        int score=0;
        int choice;
        String[] Questions={"1. What is the main function of the router?", 
                            "\n2. Which part of the computer is considerd the brain?",
                            "\n3. When was computer launched?",
                            "\n4. Who is known as the father of computer?",
                            "\n5. What was the fist programing language?"};
        String[][] Options={{"1. Storing files", "2. Encrypting data", "3. Directing internet traffic", "4. Managing passwords"},
                            {"1. CPU","2. Hardrive","3. Ram","4. GPU"},      
                            {"1. 2000 ","2. 2004","3. 2006","4. 2010"},
                            {"1. Steve Jobs","2. Bill Gates","3. Alan Turing","4. Charles Babbage"},                  
                            {"1. Cobol ","2. C","3. Fortran","4. Assembly"},

    };
        System.out.println("\nWELCOME TO JAVA QUIZ GAME");
        System.out.println("-------------------------\n");
        
        for(int i=0; i<Questions.length;i++ ){
            System.out.println(Questions[i]);
            System.out.println();
            for(String option:Options[i]){
               System.out.println(option);
                }
            System.out.print("Your choice: ");
            choice=sc.nextInt();
            
            if(choice==answers[i]){
                System.out.println("Correct!");
            score++;
                }
            else{System.out.println("Wrong!");}
    }
     System.out.println("Your score is "+score+"/"+Questions.length);
        sc.close();
        }
    }
