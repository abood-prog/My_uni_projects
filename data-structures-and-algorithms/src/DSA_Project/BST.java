package DSA_Project;

public class BST {
    private BSTNode root;
    public BST (){
        root=null;
    }



    public void insert(Course c) {
        root = insertRec(root, c);
    }

    public BSTNode insertRec(BSTNode n,Course c){

        if(n==null){
            return new BSTNode(c);
        }

        if (c.getGrade() < n.getCourse().getGrade()) {
            n.setLeft(insertRec(n.getLeft(), c));
        }
        // If the new grade is greater than or equal to the current node, it goes RIGHT
        else {
            n.setRight(insertRec(n.getRight(), c));
        }
        return n;
    }

    public void searchByGrade(int grade) {
        System.out.println("--- Searching for courses with grade: " + grade + " ---");
        boolean found = searchRec(root, grade);
        if (!found) {
            System.out.println("No completed courses found with that grade.");
        }
    }

    private boolean searchRec(BSTNode current, int grade) {
        if (current == null) {
            return false;
        }

        boolean foundMatch = false;

        if (current.getCourse().getGrade() == grade) {
            current.getCourse().printCourseInfo();
            System.out.println("-------------------------");
            foundMatch = true;
            // Continue searching down the right side in case there are duplicate grades
            searchRec(current.getRight(), grade);
        } else if (grade < current.getCourse().getGrade()) {
            foundMatch = searchRec(current.getLeft(), grade);
        } else {
            foundMatch = searchRec(current.getRight(), grade);
        }

        return foundMatch;
    }


    public void printLowestGrade(){
    if (root==null){
        System.out.println("There is no courses in the current system ");
        return;
    }
        BSTNode current = root;
        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        System.out.println("--- Lowest Graded Course ---");
        current.getCourse().printCourseInfo();


    }

    public void printHighestGrade(){
        if (root==null){
            System.out.println("There is no courses in the current system ");
            return;
        }
        BSTNode current = root;
        while (current.getRight() != null) {
            current = current.getRight();
        }
        System.out.println("--- Highest Graded Course ---");
        current.getCourse().printCourseInfo();
    }


    // --- 5. DELETION LOGIC ---
    public void remove(Course c) {
        root = removeRec(root, c);
    }

    private BSTNode removeRec(BSTNode current, Course c) {
        if (current == null) {
            return null; // The tree is empty or the course wasn't found
        }

        // Navigate the tree based on the grade
        if (c.getGrade() < current.getCourse().getGrade()) {
            current.setLeft(removeRec(current.getLeft(), c));
        } else if (c.getGrade() > current.getCourse().getGrade()) {
            current.setRight(removeRec(current.getRight(), c));
        } else {
            // The grades match! Now verify it is the EXACT course using the Course ID
            if (!current.getCourse().getCourseID().equals(c.getCourseID())) {
                // If it's a different course with the same grade, keep searching down the right side
                current.setRight(removeRec(current.getRight(), c));
                return current;
            }

            // WE FOUND THE EXACT COURSE. Now handle the 3 deletion cases:

            // Case 1 & 2: Node has only one child or no children (leaf node)
            if (current.getLeft() == null) {
                return current.getRight();
            } else if (current.getRight() == null) {
                return current.getLeft();
            }

            // Case 3: Node has two children
            // Find the In-Order Successor (the smallest value in the right subtree)
            BSTNode successor = findMin(current.getRight());

            // Replace the current node's course with the successor's course
            current.setCourse(successor.getCourse());

            // Delete the successor from the right subtree to avoid having a duplicate
            current.setRight(removeRec(current.getRight(), successor.getCourse()));
        }
        return current;
    }

    // Helper method to find the smallest node in a given subtree
    private BSTNode findMin(BSTNode current) {
        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        return current;
    }
}
