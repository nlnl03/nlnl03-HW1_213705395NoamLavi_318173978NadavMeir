import java.io.File;
import java.time.LocalDateTime;
import java.util.ArrayList;
public final class EmailMessage extends Message implements IDigital
{
    private String subject;
    private ArrayList<File> attachments;

    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) throws IllegalArgumentException {
        if (subject == null || subject.isEmpty()) {
            throw new IllegalArgumentException("Subject cannot be null or empty");
        }
        this.subject = subject.trim();
    }

    public ArrayList<File> getAttachments() {
        return new ArrayList<>(attachments);
    }

    //
    public EmailMessage(String sender, String recipient, String content, LocalDateTime sendDate, String subject, ArrayList<File> attachments) {
        super(sender, recipient, content, sendDate);
        setSubject(subject);
        if (attachments == null) this.attachments = new ArrayList<>();
        else this.attachments = new ArrayList<>(attachments);
    }

    public EmailMessage(String sender, String recipient, String content, String subject){
        this(sender, recipient, content, LocalDateTime.now(), subject, new ArrayList<>());
    }

<<<<<<< HEAD
    public void addAttachment(File f) throws AttachmentException {
        if (f == null) {
            throw new AttachmentException("Attachment cannot be null");
=======
    @Override
    public String toString() {
        return super.toString() + "\nSubject: " + subject + "\nAttachments: " + attachments.size();
    }
    
    public String printCommunicationMethod() {
        return "Sent via Email Server.";
    }

    @Override
    public String generatePreview() {
        String subj = (this.subject == null) ? "" : this.subject.trim();
        String senderName = (this.sender == null) ? "" : this.sender;
        return "[Email] Subject: " + subj + " | From: " + senderName;
    }    
    
    public void addAttachment(File attachment) {
        if (attachment == null) {
            throw new IllegalArgumentException("Attachment cannot be null");
>>>>>>> a048bb1b9b41beac1e73451e662fcab666459781
        }
        attachments.add(f);
    }

    public void removeAttachment(File attachment) throws AttachmentException {
        if (attachment == null) {
            throw new AttachmentException  ("Attachment cannot be null");
        }
        boolean removedAny = false;
        for (int i = attachments.size() - 1; i >= 0; i--) {
            File f = attachments.get(i);
            if (f.equals(attachment)) {
                attachments.remove(i);
                removedAny = true;
            }
        }
<<<<<<< HEAD
            if (!removedAny) 
                throw new AttachmentException("Attachment not found: " + attachment); 
=======
        if (!removedAny) {
            throw new AttachmentException("Attachment not found: " + attachment);
        }
>>>>>>> a048bb1b9b41beac1e73451e662fcab666459781
    }

    @Override
    public String toString() {
        return super.toString() + "\nSubject: " + subject + "\nAttachments: " + attachments.size();
    }
    
    @Override public String printCommunicationMethod() {
        return "Sent via Email Server.";
    }

     @Override public String generatePreview() {
        return "[Email] Subject: " + subject + " | From: " + sender;
    } 
    
  
}