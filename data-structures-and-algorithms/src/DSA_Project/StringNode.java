package DSA_Project;

public class StringNode extends node {

    public String getS() {
        return s;
    }

    public void setS(String s) {
        this.s = s;
    }

    private String s;

    public StringNode(String s){
        this.s=s;
        super.setNext(null);
    }



}
