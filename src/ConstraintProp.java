public class ConstraintProp {

    public boolean AC3(Arc arc) { //initial grid

        return arcConsistency(arc);
    }
    
    private boolean arcConsistency(Arc arc){
        //total of each tile of n1 (parent) <= n2 (current) and vice versa
        //total of targets of n1 (parent) >= n2 (current) and vice versa
        boolean consistent = true;
        Node l = arc.left();
        Node r = arc.right();
        if(r.distLayout > l.distLayout){
            consistent = false;
        }
        if(r.distColor < l.distColor){
            consistent = false;
        }
        for(int i=0;i<l.currentLayoutCount.length;i++){
            if(l.currentLayoutCount[i] > r.currentLayoutCount[i]){
                consistent = false;
            }
            if(r.currentLayoutCount[i] < l.currentLayoutCount[i]){
                consistent =  false;
            }
        }
        for(int i=0;i<l.currentColorCount.length;i++){
            if(l.currentColorCount[i] < r.currentColorCount[i]){
                consistent =  false;
            }
            if(r.currentColorCount[i] > l.currentColorCount[i]){
                consistent =  false;
            }
        }
        return consistent;
    }
    public Arc arcCreate(Node n1){
        Arc temp;
        temp = new Arc(n1.parent, n1);
        return temp;
    }
}
