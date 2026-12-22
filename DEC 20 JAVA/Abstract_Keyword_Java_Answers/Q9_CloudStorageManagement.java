abstract class CloudFile {
    public static final double MAX_FILE_SIZE_MB = 5000.0;
    private final String fileName;
    protected final double sizeMB;
    CloudFile(String fileName, double sizeMB) { this.fileName = fileName; this.sizeMB = sizeMB; }
    final boolean validate() {
        return sizeMB > 0 && sizeMB <= MAX_FILE_SIZE_MB;
    }
    abstract double calculateStorageCost();
    final void displayCost() {
        if (validate()) System.out.printf("%s | Size: %.2f MB | Cost: %.2f%n",
                                          fileName, sizeMB, calculateStorageCost());
        else System.out.println(fileName + ": Invalid size; maximum is " + MAX_FILE_SIZE_MB + " MB.");
    }
}
class ImageFile extends CloudFile {
    ImageFile(String n, double s) { super(n, s); }
    @Override double calculateStorageCost() { return sizeMB * 0.02; }
}
class VideoFile extends CloudFile {
    VideoFile(String n, double s) { super(n, s); }
    @Override double calculateStorageCost() { return sizeMB * 0.05; }
}
class DocumentFile extends CloudFile {
    DocumentFile(String n, double s) { super(n, s); }
    @Override double calculateStorageCost() { return sizeMB * 0.01; }
}
public class Q9_CloudStorageManagement {
    public static void main(String[] args) {
        CloudFile[] files = { new ImageFile("photo.jpg", 20),
            new VideoFile("clip.mp4", 800), new DocumentFile("report.pdf", 10) };
        for (CloudFile f : files) f.displayCost();
    }
}