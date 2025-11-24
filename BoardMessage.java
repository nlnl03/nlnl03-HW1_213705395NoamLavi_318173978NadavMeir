import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

<<<<<<< HEAD
enum PriorityType {REGULAR, URGENT, CRITICAL}

public final class BoardMessage extends Message
{
=======


public class BoardMessage extends Message
{
    
    enum PriorityType
    {
    REGULAR,
    URGENT,
    CRITICAL
    }
    
>>>>>>> a048bb1b9b41beac1e73451e662fcab666459781
    private PriorityType priority;
    private LocalDate expirationDate;
        
    public PriorityType getPriority() {
        return priority;
    }
    public void setPriority(PriorityType priority) throws IllegalArgumentException {
        if (priority == null) {
            throw new IllegalArgumentException("Priority cannot be null");
        }
        this.priority = priority;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) throws IllegalArgumentException {
        if (expirationDate == null) {
            throw new IllegalArgumentException("Expiration date cannot be null.");
        }
        this.expirationDate = expirationDate;
    }
    

    public BoardMessage(String sender, String recipient, String content, LocalDateTime sendDate, PriorityType priority, LocalDate expirationDate) {
        super(sender, recipient, content, sendDate); 
        setPriority(priority);
        setExpirationDate(expirationDate);
    }
    public BoardMessage(String sender, String recipient, String content, LocalDate expirationDate){
        this(sender, recipient, content, LocalDateTime.now(), PriorityType.REGULAR, expirationDate);
    }

    @Override
    public String toString() {
        return super.toString() + "\nPriority: " + priority + "\nExpiration Date: " + expirationDate;
    }

    public long daysUntilExpiration() {
        if (expirationDate == null) {
            return -1;
        }
        return ChronoUnit.DAYS.between(LocalDate.now(), expirationDate);
    }
<<<<<<< HEAD

  @Override public String generatePreview() {
        String author = sender;
        String previewContent = content.length() <= 15 ? content : content.substring(0, 15) + "...";
        return "[Board] " + author + ": " + previewContent;
=======
    
    @Override
    public String generatePreview() {
        String senderName = (this.sender == null) ? "" : this.sender;
        String contentStr = (this.content == null) ? "" : this.content.trim();
        int maxLen = 15;
        String shortened = contentStr.length() > maxLen ? contentStr.substring(0, maxLen) + "..." : contentStr;
        String tag = (this instanceof BoardMessage) ? "Board" : "Message";
        return "[" + tag + "] " + senderName + ": " + shortened;
>>>>>>> a048bb1b9b41beac1e73451e662fcab666459781
    }
}
