import filesystem.*;

public class Main {
    public static void main(String[] args) {
        Directory root = new Directory("root");
        Directory docs = new Directory("docs");
        Directory images = new Directory("images");

        root.add(new File("readme.txt", 0.1));
        root.add(docs);
        root.add(images);
        docs.add(new File("report.pdf", 2.5));
        docs.add(new File("notes.txt", 0.3));
        images.add(new File("photo.jpg", 4.2));
        images.add(new File("logo.png", 1.1));

        SizeCalculatorVisitor sizeVisitor = new SizeCalculatorVisitor();
        root.accept(sizeVisitor);
        System.out.printf("Total size: %.1f MB%n", sizeVisitor.getTotalSize());

        SearchVisitor searchVisitor = new SearchVisitor(".txt");
        root.accept(searchVisitor);
        System.out.println("Files matching .txt:");
        for (File f : searchVisitor.getMatches()) {
            System.out.println(" - " + f.getName() + " (" + f.getSize() + " MB)");
        }
    }
}