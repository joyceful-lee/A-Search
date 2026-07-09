import java.util.Arrays;

class Tile{
    char[] value;
    char[] layout;
    
    // tile = [x,y], where x = value and y = whether covered or uncovered
    public Tile(char[] val, char[] lay){
        value = val;
        layout = lay;
    }
    
    public String toString(){
        String result = "";
        result+= ("Value: ");
        result += Arrays.toString(this.value);
        result += (" Layout: ");
        result += Arrays.toString(this.layout);
        
        return result;
    }
}

public class Node {
    Tile[] tiles;
    Node parent;
    int[] layoutTarget; // Goal values given
    int[] colorTarget; // Goal values given
    int distColor; //distance from current value to target
    int distLayout; //distance from current value to target
    int[] currentLayoutCount; //current number of layouts
    int[] currentColorCount; //current number of colors
    
    public Node(Tile[] tile, int[] targetNum, int[] tileCount){
        tiles = tile;
        layoutTarget = tileCount;
        colorTarget = targetNum;
        currentLayoutCount = layoutNumberCalc();
        currentColorCount = targetNumberCalc();
        distLayout = tileCount[0] + tileCount[1] + tileCount[2];
        distColor = currentColorCount[0] + currentColorCount[1] +
                currentColorCount[2] + currentColorCount[3];
    }
    
    public Node(Node base){
        this.tiles = new Tile[base.tiles.length];
        this.layoutTarget = base.layoutTarget;
        this.colorTarget = base.colorTarget;
        this.distColor = base.distColor;
        this.distLayout = base.distLayout;
        this.parent = base;
        this.currentLayoutCount = base.layoutNumberCalc();
        this.currentColorCount = base.targetNumberCalc();
        for(int i = 0; i<base.tiles.length;i++){
            this.tiles[i] = new Tile(base.tiles[i].value, base.tiles[i].layout);
        }
    }
    
    public int[] layoutNumberCalc(){
        int oneCount = 0;
        int[] numCalc = new int[3];
        for (Tile tile : tiles) {
            for (int j = 0; j < tile.layout.length; j++) {
                if (tile.layout[j] == '1') {
                    oneCount++;
                }
                if (j == tile.layout.length - 1 && oneCount == 12) {
                    numCalc[0] += 1;
                    oneCount = 0;
                }
                if (j == tile.layout.length - 1 && oneCount == 16) {
                    numCalc[2] += 1;
                    oneCount = 0;
                }
                if (j == tile.layout.length - 1 && oneCount == 7) {
                    numCalc[1] += 1;
                    oneCount = 0;
                }
            }
        }
        return numCalc;
    }
    
    public int[] targetNumberCalc(){
        int one = 0, two = 0, three = 0, four = 0;
        int[] numCalc = new int[4];
        for (Tile tile : tiles) {
            for (int j = 0; j < tile.value.length; j++) {
                if (tile.value[j] == '1' && tile.layout[j] == '0') {
                    one++;
                }
                if (tile.value[j] == '2' && tile.layout[j] == '0') {
                    two++;
                }
                if (tile.value[j] == '3' && tile.layout[j] == '0') {
                    three++;
                }
                if (tile.value[j] == '4' && tile.layout[j] == '0') {
                    four++;
                }
            }
        }
        numCalc[0] = one;
        numCalc[1] = two;
        numCalc[2] = three;
        numCalc[3] = four;
        
        return numCalc;
    }
    
    public boolean layoutNumberCheck(){
        for(int i = 0; i< currentLayoutCount.length;i++){
            if(this.currentLayoutCount[i] != this.layoutTarget[i]){
                return false;
            }
        }
        return true;
    }

    public boolean layoutCheck(){
        for(int i = 0; i< currentLayoutCount.length;i++){
            if(this.currentLayoutCount[i] > this.layoutTarget[i]){
                return false;
            }
        }
        return true;
    }

    public boolean targetCheck(){
        for(int i = 0; i < currentColorCount.length; i++){
            if(this.currentColorCount[i] < this.colorTarget[i]){
                return false;
            }
        }
        return true;
    }
    
    public void changeLayout(int tile, int option, int el){
        Layouts layouts = new Layouts();
        switch (option) {
            case (0) -> this.tiles[tile].layout = layouts.getOuter();
            case (1) -> this.tiles[tile].layout = layouts.getEl(el);
            case (2) -> this.tiles[tile].layout = layouts.getFull();
        }
        this.currentLayoutCount = layoutNumberCalc();
        this.currentColorCount = targetNumberCalc();
    }
    
    public boolean targetNumberCheck(){
        for(int i = 0; i<this.currentColorCount.length; i++) {
            if (this.currentColorCount[i] != this.colorTarget[i]) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object o) {
        Node test = (Node)o;
        // If there are different solution values
        for(int i = 0; i< currentLayoutCount.length; i++) {
            if (this.currentLayoutCount[i] != test.currentLayoutCount[i]) {
                return false;
            }
        }
        for(int i = 0; i< currentColorCount.length; i++) {
            if (this.currentColorCount[i] != test.currentColorCount[i]) {
                return false;
            }
        }
        // If any tiles aren't the same, they aren't the same Node
        for (int i = 0; i < tiles.length; i++) {
            if (!Arrays.toString(this.tiles[i].layout).equals(Arrays.toString(test.tiles[i].layout))) {
                return false;
            }
        }
        return true;
    }
    
    public String toString(){
        Layouts layout = new Layouts();
        StringBuilder result = new StringBuilder();
        result.append("Variable:");
        for(int i = 0; i < this.tiles.length;i++){
            result.append("\n");
            result.append("\t | \t Tile: ").append(i).append("\t | \t");
            result.append(this.tiles[i]);
            if(Arrays.toString(this.tiles[i].layout).equals
                    (Arrays.toString(layout.getFull()))){
                result.append("FULL");
            }
            if(Arrays.toString(this.tiles[i].layout).equals
                    (Arrays.toString(layout.getOuter()))){
                result.append("OUTER");
            }
            for(int j = 0; j < 4; j++){
                if(Arrays.toString(this.tiles[i].layout).equals
                        (Arrays.toString(layout.getEl(j)))){
                    result.append("EL ").append(j);
                }
            }
            
        }
        result.append("\n");
        result.append("Tile Layout Count: ");
        result.append(Arrays.toString(layoutNumberCalc()));
        result.append("\n");
        result.append("Tile Layout Need: ");
        result.append("[OUTER ").append(this.layoutTarget[0]).append(", EL ").append(this.layoutTarget[1]).append(", FULL ").append(this.layoutTarget[2]).append("]");
        result.append("\n");
        result.append("Target Number Count: ");
        result.append(Arrays.toString(targetNumberCalc()));
        result.append("\n");
        result.append("Target Number Need: ");
        result.append("[1: ").append(this.colorTarget[0]).append(", 2: ").append(this.colorTarget[1]).append(", 3: ").append(this.colorTarget[2]).append(", 4: ").append(this.colorTarget[3]).append("]");
        result.append("\n");
        result.append("Target Difference: ").append(this.distColor).append("\n");
        result.append("Layout Difference: ").append(this.distLayout);
        return result.toString();
    }
}
