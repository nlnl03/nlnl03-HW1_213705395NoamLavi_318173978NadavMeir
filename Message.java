
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public abstract class Message {
    protected String sender;
    protected String content;
    protected LocalDateTime sendDate;
    protected String recipient;

    //get set
    public String getSender() {
        return sender;
    }
    public String getContent() {
        return content;
    }
    public LocalDateTime getSendDate() {
        return sendDate;
    }
    public String getRecipient() {
        return recipient;
    } 

    public void setSender(String sender) throws IllegalArgumentException {
     if (sender == null || sender.isEmpty()) {
            throw new IllegalArgumentException("Sender cannot be null or empty");
    }
        this.sender = sender.trim();
    }
    public void setContent(String content) throws IllegalArgumentException {
     if (content == null || content.isEmpty()) {
            throw new IllegalArgumentException("Content cannot be null or empty");
     }
        this.content = content.trim();
    }
 
    public void setRecipient(String recipient) throws IllegalArgumentException {
     if (recipient == null || recipient.isEmpty()) {
            throw new IllegalArgumentException("Recipient cannot be null or empty");
     }  
        this.recipient = recipient.trim();
    }
    //
    public Message(String sender, String recipient, String content, LocalDateTime sendDate) {
       setContent(content);
       setSender(sender);
       setRecipient(recipient);

        if (sendDate == null) {
            this.sendDate = LocalDateTime.now();
        } else {
            this.sendDate = sendDate;
        }
     }

    public Message(String sender, String recipient, String content){
        this(sender, recipient, content, LocalDateTime.now());
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return "Message{sender='" + sender + "', recipient='" + recipient + "', sendDate=" + sendDate.format(fmt) + ", content='" + content + "'}";
    }

    public boolean find(ArrayList<String> keywords) {
        String lowerContent = content.toLowerCase(); // convert message content to lowercase
        for (String keyword : keywords) {
            if (lowerContent.contains(keyword.toLowerCase())) { // compare lowercase
                return true;
            }
        }
        return false;
    }
    public int getWordCount() {
        if (this.content == null || this.content.isEmpty()) {
            return 0;
        }
        String[] words = this.content.trim().split("\\s+");
        return words.length;
    }

    public abstract String generatePreview();
        

}