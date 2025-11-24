
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;

public class Main {
    private static ArrayList<Message> messages = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
public static void main(String[] args) {
    seedData();

       ArrayList<Message> messages = new ArrayList<>();
        
        boolean exit = false;
        while (!exit) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    addMessageInteractive();
                    break;
                case "2":
                    deleteMessageInteractive();
                    break;
                case "3":
                    printAllMessages();
                    break;
                case "4":
                    countMessagesContainingWords();
                    break;
                case "5":
                    printDigitalMessagesOnly();
                    break;
                case "6": // האופציה הנוספת לבחירתנו
                    printAllPreviews();
                    break;
                case "7":
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    System.out.println();
            }
        }

        System.out.println("End of program!");
        scanner.close();

    }
    public static void seedData()
    {
        messages.add(new EmailMessage("Yossi Kaufman", "Aviad Baron", "Hello Aviad, how are you?", "Just checking up"));
        messages.add(new EmailMessage("Aviad Baron", "Yossi Kaufman", "Hi Yossi, I'm fabulous, thanks!", "Re: Just checking up"));
 

        messages.add(new BoardMessage("Admin", "All Users", "System maintenance scheduled for tonight.", LocalDate.now().plusDays(1)));
        messages.add(new BoardMessage(
            "Dana",                               
            "Staff",                                
            "Important update to the access policy",
            LocalDateTime.now(),    
            PriorityType.CRITICAL,         
            LocalDate.now().plusDays(3)        
        ));

     try {
        messages.add(new SMSMessage(
            "Noam",
            "Hi !",
            "Meeting at 5pm",
            "050-1234567"
        ));

        messages.add(new SMSMessage(
            "Levi",
            "What's up?",
            "Got it, see you then!",
            "052-7654321"
        ));
    } catch (SMSFormatException e) {
        System.out.println("Invalid phone number: " + e.getMessage());
    }
 }
   
    
    public static void AddingEmailMessage() {
       String subject = scanner.nextLine().trim();
        System.out.println("Enter attachments (comma separated file names) or leave empty:");
        String attachmentsLine = scanner.nextLine().trim();
    }

    private static void printMenu() {
     
        System.out.println("Choose an option from below:");
        System.out.println("1. Add a new message");
        System.out.println("2. Delete a message");
        System.out.println("3. Print all messages");
        System.out.println("4. Print all non-empty messages");
        System.out.println("5. Print all digital messages");
        System.out.println("6. Print all previews");
        System.out.println("7. Exit"); 
    }
     private static void addMessageInteractive() {
            System.out.println("Choose type to add: 1-Board, 2-Email, 3-SMS");
            String t = scanner.nextLine().trim();
            try {
                switch (t) {
                    case "1":
                        System.out.print("Sender: ");
                        String bs = scanner.nextLine();
                        System.out.print("Recipient: ");
                        String br = scanner.nextLine();
                        System.out.print("Content: ");
                        String bc = scanner.nextLine();
                        System.out.print("Expiration date (dd-MM-yy): ");
                        String bcexp = scanner.nextLine().trim();

                        DateTimeFormatter formatter = new DateTimeFormatterBuilder()
                                .appendPattern("dd-MM-")
                                .appendValueReduced(ChronoField.YEAR, 2, 2, 1900)
                                .toFormatter();

                        LocalDate expirationDate = null;
                        try {
                            expirationDate = LocalDate.parse(bcexp, formatter);
                        } catch (DateTimeParseException e) {
                            System.out.println("Invalid date format. Please use dd-MM-yy (e.g., 12-11-99).");
                            break;  
                        }
                        PriorityType pr = PriorityType.REGULAR; 

                        while (true) {
                            System.out.print("Priority (REGULAR/URGENT/NOTIFICATION) or press Enter for default: ");
                            String p = scanner.nextLine().trim();

                            if (p.isEmpty()) {
                                pr = PriorityType.REGULAR;  
                                break;
                            }

                            try {
                                pr = PriorityType.valueOf(p.toUpperCase());
                                break;  
                            } catch (IllegalArgumentException e) {
                                System.out.println("Invalid priority. Please enter REGULAR, URGENT, or NOTIFICATION.");
                            }
                        }

                        BoardMessage bm = new BoardMessage(bs, br, bc, LocalDateTime.now(), pr, expirationDate);
                        messages.add(bm);
                        System.out.println("Board message added.");     
                        break;
                    case "2":
                        System.out.print("Sender: ");
                        String es = scanner.nextLine();
                        System.out.print("Recipient (email): ");
                        String er = scanner.nextLine();
                        System.out.print("Subject: ");
                        String subj = scanner.nextLine();
                        System.out.print("Content: ");
                        String ec = scanner.nextLine();
                        EmailMessage em = new EmailMessage(es, er, ec, LocalDateTime.now(), subj, new ArrayList<>());

                        System.out.print("Add attachment? (y/n): ");
                        String aa = scanner.nextLine().trim();
                        while (aa.equalsIgnoreCase("y")) {
                            System.out.print("Attachment name: ");
                            String an = scanner.nextLine();
                            System.out.print("Attachment type: ");
                            String at = scanner.nextLine();
                            try {
                                em.addAttachment(new File(an, at));
                            } catch (IllegalArgumentException ia) {
                                System.out.println("Invalid attachment: " + ia.getMessage());
                            }
                             System.out.print("Add another? (y/n): ");
                            aa = scanner.nextLine().trim();
                        }
                        messages.add(em);
                        System.out.println("Email message added.");
                        break;
                     case "3":
                        System.out.print("Sender: ");
                        String ss = scanner.nextLine();
                        System.out.print("Recipient: ");
                        String sr = scanner.nextLine();
                        
                        String pn;
                        while (true) {
                            System.out.print("Phone number for SMS: ");
                            pn = scanner.nextLine().trim();

                            try {
                                // validate phone number using the same logic as setPhoneNumber
                                if (pn == null || pn.isEmpty()) {
                                    throw new SMSFormatException("Phone number cannot be empty for SMS.");
                                }
                                String digits = pn.replaceAll("[^0-9]", "");
                                if (digits.length() < 10) {
                                    throw new SMSFormatException("Phone number seems invalid: " + pn);
                                }
                                pn = digits; // cleaned-up number
                                break; // valid phone number, exit loop
                            } catch (SMSFormatException e) {
                                System.out.println("Invalid phone number: " + e.getMessage());
                                System.out.println("Please enter a valid phone number (at least 10 digits).");
                            }
                        }

                        System.out.print("Content: ");
                        String sc = scanner.nextLine();
                        SMSMessage sm = new SMSMessage(ss, sc, LocalDateTime.now(), sr, pn);
                        messages.add(sm);
                        System.out.println("SMS message added.");
                        break;
                    default:
                        System.out.println("Invalid type.");
                }
            } catch (IllegalArgumentException ia) {
                System.out.println("Invalid input: " + ia.getMessage());
            } catch (AttachmentException ae) {
                System.out.println("Attachment error: " + ae.getMessage());
            } catch (SMSFormatException se) {
                System.out.println("SMS format error: " + se.getMessage());
            } catch (Exception ex) {
                System.out.println("Error adding message: " + ex.getMessage());
            }
        }

    private static void deleteMessageInteractive() {
        printAllMessages();
        System.out.print("Enter index to delete (starting at 0): ");
        String s = scanner.nextLine().trim();
        try {
            int idx = Integer.parseInt(s);
            if (idx < 0 || idx >= messages.size()) {
                System.out.println("Index out of range.");
            } else {
                Message removed = messages.remove(idx);
                System.out.println("Removed: " + removed.generatePreview());
            }
        } catch (NumberFormatException nfe) {
            System.out.println("Please enter a valid integer.");
        }
    }

    private static void printAllMessages() {
        System.out.println("\n--- All messages (" + messages.size() + ") ---");
        for (int i = 0; i < messages.size(); i++) {
            System.out.println("[" + i + "] " + messages.get(i).toString());
            System.out.println();
        }
    }

private static void countMessagesContainingWords() {
    System.out.print("Enter comma-separated words to search for: ");
    String line = scanner.nextLine().trim();

    if (line.isEmpty()) {
        System.out.println("No words entered. Returning to menu.");
        return;
    }

    // Split input and convert to lowercase
    String[] parts = line.split(",");
    ArrayList<String> keywords = new ArrayList<>();
    for (String p : parts) {
        String word = p.trim();
        if (!word.isEmpty()) {
            keywords.add(word.toLowerCase());
        }
    }

    // Count messages containing at least one keyword
    int count = 0;
    for (Message m : messages) {
        if (m.find(keywords)) {
            count++;
        }
    }

    System.out.println("Messages containing at least one of the words: " + count);
}

    private static void printDigitalMessagesOnly() {
        System.out.println("\n--- Digital messages only ---");
        for (Message m : messages) {
            if (m instanceof IDigital) {
                IDigital d = (IDigital) m;
                System.out.println(m.generatePreview() + " || Method: " + d.printCommunicationMethod());
            }
        }
    }

    private static void printAllPreviews() {
        System.out.println("\n--- Previews ---");
        for (Message m : messages) {
            System.out.println(m.generatePreview());
        }
    }

}
