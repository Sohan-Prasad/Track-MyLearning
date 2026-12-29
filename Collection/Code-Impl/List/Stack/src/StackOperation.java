import java.util.Stack;

public class StackOperation {

    public static void main(String[] args) {

        Stack<String> history = new Stack<>();

        // 1. Visit web pages
        history.push("Google");
        history.push("YouTube");
        history.push("GitHub");
        history.push("LinkedIn");

        System.out.println("Browser History: " + history);

        // 2. Get current page
        System.out.println("Current Page: " + history.peek());

        // 3. Press Back button
        System.out.println("Going Back From: " + history.pop());

        // 4. Current page after going back
        System.out.println("Current Page: " + history.peek());

        // 5. Check whether history is empty
        System.out.println("Is History Empty? " + history.empty());

        // 6. Search for a page
        System.out.println("GitHub Position: " + history.search("GitHub"));

        // 7. Display remaining history
        System.out.println("Remaining History: " + history);
    }
}
