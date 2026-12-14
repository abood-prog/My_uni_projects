package DSA_Project;

public class Stack {
    private DLL stack;
    private node top;
    Stack(){
        stack= new DLL();
        top=null;
    }

    public void push(String action,Course c){
        StringNode action1= new StringNode(action);
        CourseNode courseID1= new CourseNode(c);
        stack.addFirst(action1);
        stack.addFirst(courseID1);
        top=stack.getHead();



    }

    public void pop(){
        top=stack.getHead();
        stack.removeFirst();
        stack.removeFirst();
        top=stack.getHead();

    }

    public node getTop(){

        return top;
    }




}
