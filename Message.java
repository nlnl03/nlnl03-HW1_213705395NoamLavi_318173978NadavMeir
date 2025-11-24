
<<<<<<< HEAD
import java.time.LocalDateTime;
=======
>>>>>>> a048bb1b9b41beac1e73451e662fcab666459781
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
<<<<<<< HEAD
        return "Message{sender='" + sender + "', recipient='" + recipient + "', sendDate=" + sendDate.format(fmt) + ", content='" + content + "'}";
=======
        String formattedDate = (sendDate == null)
            ? "null"
            : sendDate.toInstant().atZone(java.time.ZoneId.systemDefault()).format(fmt);
        return "Message{sender='" + sender + "', recipient='" + recipient + "', sendDate=" + formattedDate + ", content='" + content + "'}";
>>>>>>> a048bb1b9b41beac1e73451e662fcab666459781
    }

    public boolean find(ArrayList<String> keywords) {
        for (String keyword : keywords) {
            if (content.contains(keyword)) {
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