package main;
import java.util.Scanner;
public class Main {//start of main method
    public static void main(String[] args) {
        
        System.out.println("You have successfully registered");
       System.out.println("You have successfully logged on");
       System.out.println("Welcome to Our App");
       
       MessageManager manager = new MessageManager();
       Scanner input = new Scanner(System.in);
       
       int option = 0;
       while (option!=3){
           
           System.out.println("Select One Option");
           System.out.println(
                   "1. Save Student Details"
                   + "\n2 Show recently stored student"
                   + "\n3 Quit"
                   + "\n4 Manage Students");
            System.out.println("Choose One:");
            option = input.nextInt();
            switch(option){//start of main switch cases
           case 1: 
               manager.contracts[0] = "444";
                     manager.studentDetails[0] = "Lethabo Zulu";
                     manager.studentIDs[0] = "1";
                     
                     manager.contracts[1] = "445";
                     manager.studentDetails[1] = "Reabetswe Thothela";
                     manager.studentIDs[1] = "2";
                     
                     System.out.println("Students details is saved");
                     
                     break; 
                 case 2: System.out.println("Coming Soon");
                     
                     break;
                 case 3 : System.out.println("Good Bye");break;
                 case 4 : 
                     System.out.println("Manage Student Details");
                     System.out.println("a. Search by Student ID");
                     System.out.println("\nb. Delete by contact");
                     System.out.print("Choose : ");
                     String choice = input.nextLine();
                     input.nextLine();
                     switch(choice){
                         case "a": 
                             System.out.print("Please enter Student Id to search: ");
                             String id = input.nextLine();
                             System.out.println(manager.searchMessageID(id));
                                                        
                             break;
                         case "b": 
                              System.out.print("Please enter Student Contact to Delete: ");
                             String contact = input.nextLine();
                             System.out.println("Feature coming soon! Selected: " + contact);
                                 break;
                                 
                         default: System.out.println("Invalid"); 
                 
                 }
                     
                     
                     
                     break;//part 3 or POE case
                 default: break;
             }//end of main switch
         
         
         }
         input.close();
    }//end of main method
}//end of main class
           
       
               
    
    

