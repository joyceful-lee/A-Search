public class Arc {
    private Node n1;
    private Node n2;
    
    public Arc() {
        n1 = null;
        n2 = null;
    }
    
    public Arc(Node one, Node two) {
        n1 = one;
        n2 = two;
    }
    
    public Node left() {
        return n1;
    }
    
    public Node right() {
        return n2;
    }
    
    public boolean equals(Object other) {
        if(other == null){
            return false;
        }
        if(other == this){
            return true;
        }
        if(!(other instanceof Arc)){
            return false;
        }
        Arc a = (Arc) other;
        return a.left().equals(n1) && a.right().equals(n2);
    }
}
