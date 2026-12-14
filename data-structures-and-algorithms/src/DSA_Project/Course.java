package DSA_Project;



public class Course {

   private int creditHours,grade;

    public int getCreditHours() {
        return creditHours;
    }

    public void setCreditHours(int creditHours) {
        this.creditHours = creditHours;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    private String title,courseID;

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    private boolean complete;

    public String getCourseID() {
        return courseID;
    }

    public void setCourseID(String courseID) {
        this.courseID = courseID;
    }

    public boolean isComplete() {
        return complete;
    }

    public void setComplete(boolean complete) {
        this.complete = complete;
    }

    public DLL getPreRequists() {
        return preRequists;
    }

    public void setPreRequists(DLL preRequists) {
        this.preRequists = preRequists;
    }

    private DLL preRequists;
    // !!!!!!!!!!!!!!!!
    public Course(String courseID,int creditHours,int grade, String title, boolean complete,DLL preRequists){
        this.courseID=courseID;
        this.creditHours=creditHours;
        this.grade=grade;
        this.title=title;
        this.complete=complete;
        this.preRequists=preRequists;

    }

// printing preReq !!!!!!
    public void printCourseInfo(){

        System.out.println("Course ID: "+courseID);
        System.out.println("Title: "+this.title);
        System.out.println("Credit Hours: "+creditHours);
        System.out.println("Completed ?: "+complete);
        System.out.print("Prerequisites: ");
        this.preRequists.printPreRequiests();


    }
}
