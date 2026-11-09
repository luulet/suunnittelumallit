import proxy.documents.*;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        library.addDocument("pub1", "Public content");
        library.addProtectedDocument("sec1", "Secret content", "alice");
        library.addProtectedDocument("sec2", "Another secret", "alice", "bob");

        User alice = new User("alice");
        User bob = new User("bob");

        for (String id : new String[]{"pub1", "sec1", "sec2"}) {
            Document doc = library.getDocument(id);
            System.out.println(id + " created " + doc.getCreationDate());
            for (User user : new User[]{alice, bob}) {
                try {
                    System.out.println(user.getUsername() + " reads " + id + ": " + doc.getContent(user));
                } catch (AccessDeniedException e) {
                    System.out.println("Denied: " + e.getMessage());
                }
            }
        }
    }
}