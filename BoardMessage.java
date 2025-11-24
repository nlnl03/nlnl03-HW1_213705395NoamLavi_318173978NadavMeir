import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

enum PriorityType {REGULAR, URGENT, CRITICAL}

public final class BoardMessage extends Message
{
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

  @Override public String generatePreview() {
        String author = sender;
        String previewContent = content.length() <= 15 ? content : content.substring(0, 15) + "...";
        return "[Board] " + author + ": " + previewContent;
    }
}
