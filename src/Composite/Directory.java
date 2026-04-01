package Composite;

import java.util.ArrayList;
import java.util.List;

public class Directory extends FileSystemComponent {
    private final List<FileSystemComponent> children = new ArrayList<>();

    public Directory(String name) { super(name); }

    public void add(FileSystemComponent component) {
        boolean exists = children.stream()
                .anyMatch(c -> c.getName().equals(component.getName()));
        if (exists) {
            System.out.println("[Предупреждение] '" + component.getName()
                    + "' уже существует в папке '" + name + "'");
            return;
        }
        children.add(component);
    }

    public void remove(FileSystemComponent component) {
        if (!children.contains(component)) {
            System.out.println("[Предупреждение] '" + component.getName()
                    + "' не найден в папке '" + name + "'");
            return;
        }
        children.remove(component);
        System.out.println("[Удалено] '" + component.getName() + "' из '" + name + "'");
    }

    @Override
    public long getSize() {
        return children.stream().mapToLong(FileSystemComponent::getSize).sum();
    }

    @Override
    public void display(String indent) {
        System.out.println(indent +  name
                + "  [" + formatSize(getSize()) + "]");
        children.forEach(c -> c.display(indent + "   "));
    }

    private String formatSize(long bytes) {
        if (bytes >= 1024 * 1024) return bytes / (1024 * 1024) + " MB";
        if (bytes >= 1024)        return bytes / 1024 + " KB";
        return bytes + " B";
    }
}
