package DSA_Project;


import java.util.Scanner;

public class Student {

   private DLL plan;
   private Stack undo;
   private BST search;
   private Graph courseGraph;

   public Student(){
       plan=new DLL();
       undo=new Stack();
       search=new BST();
       courseGraph= new Graph();
   }

   public void addCourse(String courseID, int creditHours, int grade, String title, boolean complete, DLL preRequists){
       Course c=new Course(courseID,creditHours,grade,title,complete,preRequists);
       CourseNode n=new CourseNode(c);
       plan.addFirst(n);
       undo.push("ADD",c);

       if(complete){
           search.insert(c);
       }
   }

    // grade between 0 and 100 check
   public void addCourseInterface(){
        String courseID,title=null;
        int grade,creditHours;
        grade=0;
        boolean complete;
        DLL preRequists=new DLL();
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter Course ID: ");
        courseID=scan.nextLine();
        System.out.println("Enter Course Title: ");
        title= scan.nextLine();
        System.out.println("Enter Credit Hours: ");
        creditHours=scan.nextInt();
        System.out.println("Did you complete the Course ? (true for YES  and false for NO): ");
        complete=scan.nextBoolean();
       if (complete) {
           System.out.println("Enter your final grade (0-100): ");
           grade = scan.nextInt();
       }
        System.out.println(" Enter -1 when you have listed all the prerequisites ");
        scan.nextLine();
        String pre;
        for(int i=1;true;i++){

            System.out.println(i+". Enter the prerequisite course ID");
            pre= scan.nextLine();
            if(pre.equals("-1")){
                break;
            }
            StringNode n= new StringNode(pre);
            preRequists.addFirst(n);
        }

        addCourse(courseID,creditHours,grade,title,complete,preRequists);



   }

   public void removeCourse(String courseID){
       CourseNode cn=plan.removeByCourseID(courseID);
       if (cn != null) {
           undo.push("REMOVE", cn.getCourse());
           if (cn.getCourse().isComplete()) {
               search.remove(cn.getCourse());
           }
       }

   }

   public void removeCourseInterface(){

    Scanner scan =new Scanner(System.in);
       System.out.println("Enter the Course ID of the course that you want to remove: ");
       String s=scan.nextLine();
       removeCourse(s);
   }


   public void printCourses(){

    plan.printLL();
   }

   // this function is for the undoF function
   public void removeWithoutStackPush(String courseID){
       CourseNode cn = plan.removeByCourseID(courseID);
       if (cn != null && cn.getCourse().isComplete()) {
           search.remove(cn.getCourse());
       }

   }

    public void addWithoutStackPush(Course c){
        CourseNode newNode = new CourseNode(c);
        plan.addFirst(newNode);
        if (c.isComplete()) {
            search.insert(c);
        }
    }
// review
   public void undoF(){

       try {
           StringNode n=(StringNode) undo.getTop().getNext();
           CourseNode cn= (CourseNode) undo.getTop();
           String op=n.getS();
           if(op.equals("ADD")){
               removeWithoutStackPush(cn.getCourse().getCourseID());
               undo.pop();
           } else if(op.equals("REMOVE")){
               addWithoutStackPush(cn.getCourse());
               undo.pop();


           } else if (op.equals("COMPLETE")) {
               Course c = cn.getCourse();

               // 1. Remove the course from the completed Grade BST
               search.remove(c);

               // 2. Revert the course properties back to their incomplete state
               c.setComplete(false);
               c.setGrade(0);

               // 3. Remove the action from the stack
               undo.pop();
           }
       } catch (Exception e) {

           System.out.println("An ERROR accord when trying to UNDO !!!!!");


       }
   }
    public void searchCompletedCourseInterface() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the exact grade (0-100) you want to search for: ");
        int searchGrade = scan.nextInt();
        search.searchByGrade(searchGrade);
    }

    public void showHighestGrade() {
        search.printHighestGrade();
    }

    public void showLowestGrade() {
        search.printLowestGrade();
    }

    public void checkUnlockedCoursesInterface() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Course ID of the course you want to check: ");
        String searchID = scan.nextLine();

        // Rebuild the matrix so it perfectly matches the current DLL
        courseGraph.buildGraph(plan);
        courseGraph.showUnlockedCourses(searchID);
    }


    // Helper method to find a course in the DLL without removing it
    private CourseNode findCourseInPlan(String courseID) {
        node current = plan.getHead();
        while (current != null) {
            try {
                CourseNode cn = (CourseNode) current;
                if (cn.getCourse().getCourseID().equals(courseID)) {
                    return cn; // Found it!
                }
            } catch (Exception e) {
                System.out.println("Warning: Invalid node found during search.");
            }
            current = current.getNext();
        }
        return null; // Not found
    }

    // The interface method to mark a course complete
    public void markCourseAsCompletedInterface() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Course ID you want to mark as completed: ");
        String searchID = scan.nextLine();

        CourseNode cn = findCourseInPlan(searchID);

        if (cn == null) {
            System.out.println("Course ID " + searchID + " not found in your plan.");
            return;
        }

        Course c = cn.getCourse();

        // Prevent accidental overrides
        if (c.isComplete()) {
            System.out.println("This course is already marked as completed with a grade of " + c.getGrade());
            return;
        }

        System.out.println("Enter the final grade you received for " + c.getTitle() + " (0-100): ");
        int newGrade = scan.nextInt();

        // 1. Update the actual course object properties
        c.setComplete(true);
        c.setGrade(newGrade);

        // 2. CRITICAL STEP: Now that it is complete, we MUST insert it into the BST
        search.insert(c);

        undo.push("COMPLETE", c);
        System.out.println("Successfully marked " + c.getTitle() + " as completed");
    }




    public void printAppInterface() {
        System.out.println("\n=========================================");
        System.out.println("   STUDENT DEGREE MANAGEMENT SYSTEM");
        System.out.println("=========================================");
        System.out.println("1. Add a New Course to Plan");
        System.out.println("2. Remove a Course from Plan");
        System.out.println("3. Print Entire Course Plan");
        System.out.println("4. Undo Last Action ");
        System.out.println("5. Search Completed Courses by Grade");
        System.out.println("6. Show Highest Graded Course");
        System.out.println("7. Show Lowest Graded Course");
        System.out.println("8. Check What Course Unlocks");
        System.out.println("9. Mark Course as Completed");
        System.out.println("-1. Exit System");
        System.out.println("=========================================");
        System.out.print("Enter your choice: ");
    }

    public void startApp() {
        Scanner scan = new Scanner(System.in);
        int choice = 0;

        do {
            printAppInterface();

            // Check if input is an integer to prevent crash on string input
            if(scan.hasNextInt()) {
                choice = scan.nextInt();
                scan.nextLine(); // consume the newline character
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scan.nextLine(); // clear the bad input
                continue;
            }

            System.out.println(); // Print a blank line for readability

            switch (choice) {
                case 1:
                    addCourseInterface();
                    break;
                case 2:
                    removeCourseInterface();
                    break;
                case 3:
                    printCourses();
                    break;
                case 4:
                    undoF();
                    System.out.println("Undo operation executed.");
                    break;
                case 5:
                    searchCompletedCourseInterface();
                    break;
                case 6:
                    showHighestGrade();
                    break;
                case 7:
                    showLowestGrade();
                    break;

                case 8:
                    checkUnlockedCoursesInterface();
                    break;
                case 9:
                    markCourseAsCompletedInterface();
                    break;
                case -1:
                    System.out.println("Exiting the Degree Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid menu option.");
                    break;
            }
        } while (choice != -1);

        scan.close();
    }

}
