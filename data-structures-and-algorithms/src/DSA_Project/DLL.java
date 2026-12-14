package DSA_Project;

public class DLL {

private node head,tail;
  public DLL(){

       head=tail=null;
   }

   public boolean isEmpty(){

       return head==null;
   }


   public void addFirst(node n){
       if(isEmpty()){
           tail=head=n;
           return;
       }

       head.setPrev(n);
       n.setNext(head);
       head=n;

   }

   public void addLast(node n ){

       if(isEmpty()){
           addFirst(n);
           return;
       }
       n.setPrev(tail);
       tail.setNext(n);
       tail=n;


   }



   public void removeFirst(){

       if(isEmpty()){
           System.out.println("ERROR  can not remove first because LL is empty");
           return;
       }

       if(head.getNext()==null){
           head=tail=null;
           return;
       }

       head=head.getNext();
       head.setPrev(null);

   }

   public void removeLast(){

       if(isEmpty()){
           System.out.println("ERROR  can not remove last because LL is empty");
           return;
       }

       if(head.getNext()==null){
           head=tail=null;
           return;
       }

       tail=tail.getPrev();
       tail.setNext(null);


   }


    // this function is specific to LL's that have a course node type of node.
   public CourseNode removeByCourseID(String toBeRemoved){

       if(isEmpty()){
           System.out.println("ERROR LL is Empty");
           return null;
       }
       node current= head;

       while(current!=null){
           try {
               CourseNode cn = (CourseNode) current;
               if (cn.getCourse().getCourseID().equals(toBeRemoved)) {
                   if (current == head && current == tail) {
                       head = tail = null;
                       return cn;
                   }
                   // Edge case 2: It's the head
                   if (current == head) {
                       removeFirst();
                       return cn;
                   }
                   // Edge case 3: It's the tail
                   if (current == tail) {
                       removeLast();
                       return cn;
                   }
                current.getPrev().setNext(current.getNext());
                current.getNext().setPrev(current.getPrev());
                return cn;
               }

           } catch (Exception e) {
               System.out.println("ERROR!!!!!!, you can not use this function if the nodes are not CourseNodes !!! ");
               return null;
           }
           current=current.getNext();
       }

       System.out.println("System can not remove course because course ID was not found");
       return null;
   }


    // print for courses NOT PreRequists
   public void printLL(){

       if(isEmpty()){
           System.out.println("LL is Empty");
       }
       node current=head;
       for(int i=1;current!=null;i++){
           // to be reviewed !!!!!!!!!!!!!!!
          try{
              System.out.println(i+"- Course Info: ");
              CourseNode cn= (CourseNode) current;
              cn.getCourse().printCourseInfo();

          } catch (Exception e) {
              System.out.println("ERROR!!!!");
              return;
          }
           current=current.getNext();

       }
   }

   public node getHead(){
       return head;
   }

    public node getTail() {
        return tail;
    }


    public void printPreRequiests(){
        if(isEmpty()){
            System.out.println("No prerequisites");

        }
        try {
            StringNode current = (StringNode) head;
            while (current != null) {
                System.out.print(current.getS() + ", ");
                current = (StringNode) current.getNext();
            }
            System.out.println();
        } catch (Exception e) {
            System.out.println("Can not do this operation");
        }
    }

}
