import java.util.ArrayList;

public class SearchAlgorithm {

    public static void main(String[] args) throws Exception {
        FileReader fr = new FileReader();
        fr.readFile("./data/input1");
        char[][] tiles = fr.getTiles();
        int[] targets = fr.getTargets();
        int[] tileCount = fr.getTileCount();
        int totalTiles = fr.getTotalTiles();
        /*
        for(int i=0;i<tiles.length;i++) {
            System.out.println(tiles[i]);
        }
        System.out.println(Arrays.toString(targets));
        System.out.println(Arrays.toString(tileCount));
         */

        cspAlg(tiles, targets, tileCount, totalTiles);
    }

    public static int cspAlg(char[][] tiles, int[] targets, int[] tileCount, int totalTiles) {
        Layouts layouts = new Layouts();
        //ArrayList<Arc> arcs = new ArrayList<>();
        ConstraintProp cp = new ConstraintProp();

        Tile[] variable = new Tile[totalTiles];
        for (int i = 0; i < totalTiles; i++) {
            variable[i] = new Tile(tiles[i], layouts.getEmptyLayout());
        }
        Node start = new Node(variable, targets, tileCount);
        ArrayList<Node> openList = new ArrayList<>();
        ArrayList<Node> closedList = new ArrayList<>();
        openList.add(start);

        while (openList.size() > 0) {
            int index = getIndex(openList);
            System.out.println(index);
            Node current = openList.get(index);
            closedList.add(current);
            System.out.println(current);

            if (current.layoutNumberCheck()) {
                if (current.targetNumberCheck()) {
                    //print solution
                    solutionPrint(current);
                    return 0;
                }
            }

            ArrayList<Node> neighbors = getAllNeighbors(current);

            for (Node test : neighbors) {
                test.parent = current;

                //node not in closed nor open set
                if (!inClosed(test, closedList) && !inOpen(test, openList)) {
                    if (!cp.AC3(cp.arcCreate(test))) {
                        openList.add(test);
                    }
                }
            }
            while (openList.contains(current)) {
                openList.remove(current);
            }
        }
        return -1;
    }

    static ArrayList<Node> getAllNeighbors(Node current) {
        ArrayList<Node> neighbors = new ArrayList<>();
        Heuristic heur = new Heuristic();
        // add EL layouts
        for (int i = 0; i < current.tiles.length; i++) {
            //Tile tile = current.tiles[i];

            //check outer
            if (current.layoutCheck() && current.targetCheck()) {
                Node neighbor = new Node(current);
                neighbor.changeLayout(i, 0, 0);
                if (neighbor.layoutCheck() && neighbor.targetCheck()) {
                    heur.mRVlCV(neighbor);
                    neighbors.add(neighbor);
                }
            }
            //check 
            if (current.layoutCheck() && current.targetCheck()) {
                for (int j = 0; j < 4; j++) {
                    Node neighbor = new Node(current);
                    neighbor.changeLayout(i, 1, j);
                    if (neighbor.layoutCheck() && neighbor.targetCheck()) {
                        heur.mRVlCV(neighbor);
                        neighbors.add(neighbor);
                    }
                }
            }

            //check full
            if (current.layoutCheck() && current.targetCheck()) {
                Node neighbor = new Node(current);
                neighbor.changeLayout(i, 2, 0);
                if (neighbor.layoutCheck() && neighbor.targetCheck()) {
                    heur.mRVlCV(neighbor);
                    neighbors.add(neighbor);
                }
            }
        }
        return neighbors;
    }

    static void solutionPrint(Node current) {
        int oneCount = 0;
        for (int i = 0; i < current.tiles.length; i++) {
            for (int j = 0; j < current.tiles[i].layout.length; j++) {
                if (current.tiles[i].layout[j] == '1') {
                    oneCount++;
                }else{
                    System.out.println(current.tiles[i].value[j]);
                }
            }
            if (oneCount == 7) {
                System.out.println("Tile " + i + ": EL");
                oneCount = 0;
            }
            if (oneCount == 16) {
                System.out.println("Tile " + i + ": FULL");
                oneCount = 0;
            }
            if (oneCount == 12) {
                System.out.println("Tile " + i + ": OUTER");
                oneCount = 0;
            }
        }
    }

    static boolean inOpen(Node node, ArrayList<Node> openList) {
        for (Node test : openList) {
            if (node.equals(test)) {
                return true;
            }
        }
        return false;
    }

    static boolean inClosed(Node node, ArrayList<Node> closedList) {
        for (Node test : closedList) {
            if (node.equals(test)) {
                return true;
            }
        }
        return false;
    }

    private static int getIndex(ArrayList<Node> openList) {
        Heuristic heur = new Heuristic();
        int minIndex = 0;
        int min2 = Integer.MAX_VALUE;
        int min = Integer.MAX_VALUE;

        //MRV = target number
            //LCV = laydiff 
        
        for (int i = 0; i < openList.size(); i++) {
            Node temp = openList.get(i);
            if(temp.distColor < min2){ // MRV
                if(temp.distLayout < min) {
                    min = temp.distLayout;
                    min2 = temp.distColor;
                    minIndex = i;
                }
            }
            if(temp.distColor == min2){ //TIE
                int index = heur.TIE(i, minIndex, openList);
                if(index != minIndex){
                    minIndex = index;
                    min = temp.distLayout;
                    min2 = temp.distColor;
                }
            }
        }
         
            return minIndex;
        }
    }
