package main;

public class MessageManager{
    

    String[] contracts = new String[10];
    String[] studentDetails  = new String[10];
    String[] studentIDs = new String[10];

    public String searchMessageID(String id) {
        for (int i = 0; i < studentIDs.length; i++) {
            if (contracts [i] != null && studentIDs[i].equals(id)) {
                return "Phone: " + studentDetails[i] + "\nMessage: " + contracts[i];
            }
        }
        return "Message not found.";
    }

    public String searchMessagePhone(String UserPhone) {
        String result = "";
        boolean found = false;

        for (int i = 0; i < studentDetails.length; i++) {
            if (studentDetails[i] != null && studentDetails[i].equals(UserPhone)) {
                result += "Message: " + contracts[i] + "\n";
                found = true;
            }
        }

        return found ? result : "Message not found.";
    }

    public String deleteMessage(String InputMessageId) {
        for (int i = 0; i < studentIDs.length; i++) {
            if (studentIDs[i] != null && studentIDs[i].equals(InputMessageId)) {
                String deleted = contracts[i];

                // Clear the message data
                studentIDs[i] = null;
                studentDetails[i] = null;
                contracts[i] = null;

                return "Message: \"" + deleted + "\" successfully deleted.";
            }
        }
        return "Message ID not found.";
    }

    public void displayReport() {
        System.out.println("\n=== Message Report ===");

        boolean hasMessages = false;

        for (int i = 0; i < contracts.length; i++) {
            if (studentIDs[i] != null) {
                hasMessages = true;

                System.out.println("Message ID: " + studentIDs[i]);
                System.out.println("Recipient: " + studentDetails[i]);
                System.out.println("Message: " + contracts[i]);
                System.out.println("---");
            }
        }

        if (!hasMessages) {
            System.out.println("No messages to display.");
        }
    }
}




    

