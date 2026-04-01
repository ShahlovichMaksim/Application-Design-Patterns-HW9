package Composite;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        // Файлы
        File readme   = new File("README.md",        2_048);
        File mainJava = new File("Main.java",        15_360);
        File utilJava = new File("Utils.java",        8_192);
        File photo1   = new File("photo1.jpg",    2_097_152);
        File photo2   = new File("photo2.jpg",    3_145_728);
        File video    = new File("video.mp4",   524_288_000);
        File report   = new File("report.pdf",    1_048_576);

        // Структура папок
        Directory src = new Directory("src");
        src.add(mainJava);
        src.add(utilJava);

        Directory photos = new Directory("photos");
        photos.add(photo1);
        photos.add(photo2);

        Directory docs = new Directory("docs");
        docs.add(readme);
        docs.add(report);

        Directory media = new Directory("media");
        media.add(photos);
        media.add(video);

        Directory project = new Directory("project");
        project.add(src);
        project.add(docs);
        project.add(media);

        // Отображение структуры
        System.out.println("=== Структура файловой системы ===");
        project.display("");

        System.out.println("\n=== Размер папок ===");
        System.out.println("src:     " + src.getSize()     / 1024 + " KB");
        System.out.println("docs:    " + docs.getSize()    / 1024 + " KB");
        System.out.println("media:   " + media.getSize()   / (1024*1024) + " MB");
        System.out.println("project: " + project.getSize() / (1024*1024) + " MB");

        // Удаление файла
        System.out.println("\n=== Удаление video.mp4 ===");
        media.remove(video);
        System.out.println("media после удаления: " + media.getSize() / (1024*1024) + " MB");

        // Проверка дубликата
        System.out.println("\n=== Попытка добавить дубликат ===");
        src.add(mainJava);

        // Отображение после изменений
        System.out.println("\n=== Обновлённая структура ===");
        project.display("");
    }
}