public final class File {
    private String fileName;
    private String fileType;

    public String getFileName() {
        return fileName;
    }
    public void setFileName(String fileName) throws IllegalArgumentException {
        if (fileName == null || fileName.isEmpty()) {
            throw new IllegalArgumentException("File name cannot be null or empty");
        }
        this.fileName = fileName.trim();
    }
    public String getFileType() {
        return fileType;
    }
    public void setFileType(String fileType) throws IllegalArgumentException{
        if (fileType == null || fileType.isEmpty()) {
            throw new IllegalArgumentException("File type cannot be null or empty");
        }
        this.fileType = fileType.trim();
    }
 
    public File(String fileName, String fileType) {
        setFileName(fileName);
        setFileType(fileType);
    }

    @Override
    public String toString() {
        return "File Name: " + fileName + "\nFile Type: " + fileType;
    }

}
