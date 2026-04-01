package Composite;

public class File extends FileSystemComponent {
    private final long size; // байты

    public File(String name, long size) {
        super(name);
        this.size = size;
    }

    @Override public long getSize() { return size; }

    @Override
    public void display(String indent) {
        System.out.println(indent + name + "  [" + formatSize(size) + "]");
    }

    private String formatSize(long bytes) {
        if (bytes >= 1024 * 1024) return bytes / (1024 * 1024) + " MB";
        if (bytes >= 1024)        return bytes / 1024 + " KB";
        return bytes + " B";
    }
}
