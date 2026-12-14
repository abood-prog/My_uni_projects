package DSA_Project;

public class CourseNode extends node {
    private Course c;
    public CourseNode(Course c){
        this.c=c;
        super.setNext(null);

    }
    public void setCourse(Course c){

        this.c=c;

    }

    public Course getCourse(){

        return this.c;
    }
}
