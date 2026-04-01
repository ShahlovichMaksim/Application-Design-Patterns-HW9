package Composite;

public abstract class FileSystemComponent {
    protected final String name;

    public FileSystemComponent(String name) { this.name = name; }

    public String getName() { return name; }

    public abstract long   getSize();
    public abstract void   display(String indent);
}
