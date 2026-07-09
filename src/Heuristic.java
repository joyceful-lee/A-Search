import java.util.ArrayList;

public class Heuristic {
    //min remaining values -> fill full layout first (add layout, count target #)
    
    public void mRVlCV(Node node){
        //options number
        int layDiff;
        layDiff = (node.layoutTarget[0] - node.currentLayoutCount[0])*12 + (node.layoutTarget[1] - node.currentLayoutCount[1])*7
                + (node.layoutTarget[2] - node.currentLayoutCount[2])*16;
        node.distLayout = layDiff; //smaller better
        
        /* WORKS FOR 0 and 2
        layDiff = (node.layoutTarget[0] - node.currentLayoutCount[0])*(16/12)
                + (node.layoutTarget[1] - node.currentLayoutCount[1])*(16/7)
                + (node.layoutTarget[2] - node.currentLayoutCount[2])*(16/16);
        node.distLayout = layDiff; //smaller better
         */
        
        //target number lenient
        int tarDiff;
        tarDiff = (node.currentColorCount[0] - node.colorTarget[0]) + (node.currentColorCount[1] - node.colorTarget[1]) 
                + (node.currentColorCount[2] - node.colorTarget[2]) + (node.currentColorCount[3] - node.colorTarget[3]);
        node.distColor = tarDiff; //smaller better
    }
    
    public int TIE(int currentIndex, int currentMin, ArrayList<Node> openList){
        //most constrained
        Node current = openList.get(currentIndex);
        Node min = openList.get(currentMin);
        if(current.distLayout > min.distLayout){
            return currentMin;
        }else{
            return currentIndex;
        }
    }
}
