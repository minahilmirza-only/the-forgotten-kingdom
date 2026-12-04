import java.util.*;

/**
 * THE FORGOTTEN KINGDOM - the 3 puzzles in one file.
 *
 * easyPuzzle   -> The Forgotten Entrance (Stack)
 * mediumPuzzle -> The Ancient Library    (Queue)
 * hardPuzzle   -> The Heart of Eternity  (Binary Search Tree)
 *
 * Every puzzle method returns true if the player solved it and
 * false if the player lost (lives finished / heart broke).
 *
 * Run: javac ForgottenKingdomPuzzles.java && java ForgottenKingdomPuzzles
 */
public class ForgottenKingdomPuzzles {

    // ------------------------------------------------------------------
    // PLAYER (replace with your teammate's Player class if you already have one)
    // ------------------------------------------------------------------
    public static class Player {
    private int lives;

    public Player(int lives) {
        this.lives = lives;
    }

    public int getLives() {
        return lives;
    }

    public void loseLife() {
        if (lives > 0) {
            lives--;
        }
    }

    public boolean isAlive() {
        return lives > 0;
    }
}


    private final Scanner sc;

    public ForgottenKingdomPuzzles(Scanner sc) {
        this.sc = sc;
    }

    // ==================================================================
    // EASY - The Forgotten Entrance (Stack: balanced brackets)
    // Wrong answer = lose 1 life. Player retries until solved or dead.
    // ==================================================================
    public boolean easyPuzzle(Player player) {
        System.out.println("\n=== THE FORGOTTEN ENTRANCE ===");
        System.out.println("The entrance is sealed by broken magic runes.");
        System.out.println("Complete each rune by typing the correct closing brackets: () [] {}");

        String[] openings = {"(", "[(", "{[("};

        for (String open : openings) {
            boolean solved = false;
            while (!solved) {
                System.out.println("\nRune: " + open);
                System.out.print("Closing brackets: ");
                String answer = sc.nextLine().trim();

                if (isBalanced(open + answer)) {
                    System.out.println("The rune glows. Correct!");
                    solved = true;
                } else {
                    player.loseLife();
                    System.out.println("Wrong! The rune burns you. Lives left: " + player.getLives());
                    if (!player.isAlive()) {
                        System.out.println("You collapsed at the entrance... GAME OVER.");
                        return false;
                    }
                }
            }
        }

        System.out.println("\nThe entrance opens!");
        return true;
    }

    // Stack is used here
    private boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((c == ')' && top != '(')
                        || (c == ']' && top != '[')
                        || (c == '}' && top != '{')) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }

    // ==================================================================
    // MEDIUM - The Ancient Library (Queue: FIFO)
    // Scrolls must be read in order: Alpha, Beta, Gamma, Delta.
    // read = dequeue the front scroll and read it
    // skip = dequeue the front scroll and enqueue it at the back
    // Reading the wrong scroll = lose 1 life.
    // ==================================================================
    public boolean mediumPuzzle(Player player) {
        System.out.println("\n=== THE ANCIENT LIBRARY ===");
        System.out.println("The scrolls are stacked in a magical line. They must be read in this order:");
        System.out.println("Alpha -> Beta -> Gamma -> Delta");
        System.out.println("Commands: 'read' = read the front scroll, 'skip' = move the front scroll to the back");

        String[] correctOrder = {"Alpha", "Beta", "Gamma", "Delta"};
        Queue<String> scrolls = new LinkedList<>(Arrays.asList("Gamma", "Alpha", "Delta", "Beta"));
        int next = 0;

        while (next < correctOrder.length) {
            System.out.println("\nScrolls (front -> back): " + scrolls);
            System.out.print("Command (read/skip): ");
            String cmd = sc.nextLine().trim().toLowerCase();

            if (cmd.equals("read")) {
                String scroll = scrolls.poll(); // dequeue
                if (scroll.equals(correctOrder[next])) {
                    System.out.println("You read scroll " + scroll + ". Correct!");
                    next++;
                } else {
                    scrolls.add(scroll); // enqueue back
                    player.loseLife();
                    System.out.println("Wrong scroll! It burns your hand. Lives left: " + player.getLives());
                    if (!player.isAlive()) {
                        System.out.println("The library swallowed you... GAME OVER.");
                        return false;
                    }
                }
            } else if (cmd.equals("skip")) {
                scrolls.add(scrolls.poll()); // dequeue then enqueue
            } else {
                System.out.println("Unknown command.");
            }
        }

        System.out.println("\nThe scrolls reveal a hidden door.");
        return true;
    }

    // ==================================================================
    // HARD - The Heart of Eternity (Binary Search Tree)
    // Part 1: search the heart's chamber (L/R at each node).
    // Part 2: open the final lock with the inorder traversal.
    // Only 3 mistakes allowed in total. If they run out, the heart
    // breaks, the player dies and the game ends.
    // ==================================================================
    private static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private TreeNode insert(TreeNode root, int v) {
        if (root == null) {
            return new TreeNode(v);
        }
        if (v < root.val) {
            root.left = insert(root.left, v);
        } else {
            root.right = insert(root.right, v);
        }
        return root;
    }

    private void inorder(TreeNode root, List<Integer> out) {
        if (root == null) {
            return;
        }
        inorder(root.left, out);
        out.add(root.val);
        inorder(root.right, out);
    }

    private void printTree(TreeNode node, int depth, String side) {
        if (node == null) {
            return;
        }
        System.out.println("  ".repeat(depth) + side + node.val);
        printTree(node.left, depth + 1, "L: ");
        printTree(node.right, depth + 1, "R: ");
    }

    public boolean hardPuzzle() {
        System.out.println("\n=== THE HEART OF ETERNITY ===");

        int[] values = {50, 30, 70, 20, 40, 60, 80, 35, 65};
        TreeNode root = null;
        for (int v : values) {
            root = insert(root, v);
        }

        int target = 65;
        int attempts = 3;

        System.out.println("The chambers branch out like a tree. The Heart is in chamber " + target + ".");
        System.out.println("At each chamber choose 'L' (smaller) or 'R' (bigger).");
        System.out.println("You can make only " + attempts + " mistakes. After that, the Heart breaks.");

        // Part 1: BST search
        TreeNode cur = root;
        while (cur != null && cur.val != target) {
            System.out.println("\nYou are in chamber " + cur.val + ".");
            System.out.print("Which way? (L/R): ");
            String dir = sc.nextLine().trim().toUpperCase();
            String correct = target < cur.val ? "L" : "R";

            if (dir.equals(correct)) {
                cur = correct.equals("L") ? cur.left : cur.right;
            } else {
                attempts--;
                System.out.println("Wrong way! The Heart flickers. Mistakes left: " + attempts);
                if (attempts == 0) {
                    return heartBreaks();
                }
            }
        }

        System.out.println("\nYou reached the Heart! But it is protected by a lock.");
        System.out.println("The wall shows the chamber map:");
        printTree(root, 0, "Root: ");

        // Part 2: inorder lock
        List<Integer> expected = new ArrayList<>();
        inorder(root, expected);

        System.out.println("\nLock code: write all chamber numbers in INORDER (left, root, right), separated by spaces.");
        while (attempts > 0) {
            System.out.print("Code: ");
            String line = sc.nextLine().trim();
            List<Integer> given = new ArrayList<>();
            try {
                if (!line.isEmpty()) {
                    for (String part : line.split("\\s+")) {
                        given.add(Integer.parseInt(part));
                    }
                }
            } catch (NumberFormatException e) {
                given.clear(); // invalid input counts as a wrong code
            }

            if (given.equals(expected)) {
                System.out.println("\nThe lock opens! The Heart of Eternity is restored.");
                System.out.println("Light spreads across the land. THE KINGDOM LIGHTS UP! YOU WIN!");
                return true;
            }
            attempts--;
            System.out.println("Wrong code! Mistakes left: " + attempts);
        }
        return heartBreaks();
    }

    private boolean heartBreaks() {
        System.out.println("\nThe Heart of Eternity cracks and breaks...");
        System.out.println("Darkness swallows you. YOU DIED. GAME OVER.");
        return false;
    }

    // ==================================================================
    // MAIN - plays the 3 puzzles one after another (for testing)
    // ==================================================================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Player player = new Player(5);
        ForgottenKingdomPuzzles puzzles = new ForgottenKingdomPuzzles(sc);

        if (!puzzles.easyPuzzle(player)) {
            return;
        }
        if (!puzzles.mediumPuzzle(player)) {
            return;
        }
        puzzles.hardPuzzle();
    }
}