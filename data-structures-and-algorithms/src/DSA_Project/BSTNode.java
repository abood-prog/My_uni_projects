package DSA_Project;

public class BSTNode {
    private Course course;
    private BSTNode left, right;

    public BSTNode(Course c) {
        this.course = c;
        this.left = null;
        this.right = null;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public BSTNode getLeft() {
        return left;
    }

    public void setLeft(BSTNode left) {
        this.left = left;
    }

    public BSTNode getRight() {
        return right;
    }

    public void setRight(BSTNode right) {
        this.right = right;
    }
}