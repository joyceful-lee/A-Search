import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

/*
 * Class to read in the input text files
 * and organizes data into usable forms
 */

public class FileReader {
    List<String> text = new ArrayList<String>();
    private int[] tileCount; // total number of tiles given by {OUTER, EL, FULL}
    private int[] targets; // target number of 1 - 4 values
    private char[][] landscape; // landscape organized in 2D array
    private char[][] tiles; // landscape organized by tiles
    private int totalTiles;
    
    // reads in file
    public void readFile(String name) throws Exception{
        ClassLoader cL = getClass().getClassLoader();
        InputStream iS = cL.getResourceAsStream(name);
        try(InputStreamReader sR = new InputStreamReader(iS, StandardCharsets.UTF_8);
            BufferedReader bR = new BufferedReader(sR)) {
            String str;

            // file -> string list
            while ((str = bR.readLine()) != null) {
                // skip comments
                if(str.trim().startsWith("#")){
                    continue;
                }
                // skip empty lines
                if(str.isEmpty()){
                    continue;
                }
                // add to array list
                text.add(str);
            }
//          System.out.println(text);

            // find landscape square dimension by searching for first '{'
            int dimension = dimensionCalc();
//          System.out.println(dimension);

            // get tile numbers
            tileCount = setTileCount(dimension);
            
            // input list -> array
            tiles = landscapeArray(dimension);
            
            // get targets
            targets = setTargets(dimension);
            
            totalTiles = findTotalTiles(tileCount);
            
        }
    }
    
    // function to calculate landscape dimension
    public int dimensionCalc(){
        int dimension = 0;
        for(int i=0;i<text.size();i++){
            if(text.get(i).charAt(0) != '{'){
                dimension++;
            }else{
                break;
            }
        }
        return dimension;
    }
    
    public int findTotalTiles(int[] tileCount){
        int totalTiles = 0;
        for(int i=0;i< tileCount.length;i++){
            totalTiles+= tileCount[i];
        }
        return totalTiles;
    }
    // function to receive landscape as an array organized by rows
    public char[][] landscapeArray(int size){
        landscape = new char[size][1];
        StringBuilder str = new StringBuilder();
        for(int j=0; j<size; j++) {
            for (int i = 0; i < text.get(0).length(); i++) {
                if (i % 2 != 0) {
                    continue;
                }
                str.append(text.get(j).charAt(i));
            }
            landscape[j] = str.toString().toCharArray();
            str.setLength(0);
        }
//       for(int i=0;i<landscape.length;i++){ // print landscape array
//          System.out.println(new String(landscape[i]));
//       }
        int totalTiles = findTotalTiles(tileCount);
        tiles = new char[totalTiles][1];
        int startR = 0, endR = 4;
        int startC = 0, endC = 4;
        int count = 0;
        int r =startR, c = startC;
        while(r<endR) { //row iteration
            while(c<endC) {
                if (count == totalTiles) {
                    break;
                }
                str.append(landscape[r][c]);
                if (r == (endR - 1) && c == (endC - 1)) {
                    tiles[count] = str.toString().toCharArray();
                    str.setLength(0);
                    count++;
                    if (endR >= size - 1) {
                        startR = 0;
                        r = startR;
                        endR = 4;
                        startC += 4;
                        endC += 4;
                        if (startC >= (size - 1)) {
                            break;
                        }
                    } else {
                        endR += 4;
                    }
                }
                c++;
            }
            r++;
            c=startC;
        }
        //for(int i=0;i<tiles.length;i++){
        //    System.out.println(new String(tiles[i]));
        //}
        return tiles;
    }
    
    // Tile values in an array: Outer(0), El(1), Full(2)
    public int[] setTileCount(int size){
        Vector<Integer> tilesTemp = new Vector<Integer>();
        for (String token : text.get(size).replaceAll
                ("\\D+", " ").trim().split("\\s+")) {
            tilesTemp.add(Integer.parseInt(token));
        }
        tileCount = new int[3];
        for(int i=0; i<3; i++) {
            for (int j = 0; j < tilesTemp.size(); j++) {
                tileCount[i] = tilesTemp.elementAt(j);
                i++;
            }
        }
        //System.out.println(Arrays.toString(tileCount));
        return tileCount;
    }
    
    // Retrieves target values of 1(0), 2(1), 3(2), 4(3)
    public int[] setTargets(int size){
        Vector<Integer> targetTemp = new Vector<Integer>();
        targets = new int[4];
        for(int i=1;i<5;i++) {
            for (String token : text.get(size + i).replaceAll
                    ("\\D+", " ").trim().split("\\s+")) {
                targetTemp.add(Integer.parseInt(token));
            }
        }
        for(int i=0; i<4; i++) {
            for (int j = 0; j < targetTemp.size(); j++) {
                if (j % 2 == 0) {
                    continue;
                }
                targets[i] = targetTemp.elementAt(j);
                i++;
            }
        }
        //System.out.println(Arrays.toString(targets));
        return targets;
    }

    // get the targets for use in main class
    public int[] getTargets() {
        return targets;
    }

    // get the landscape for use in main class
    public char[][] getTiles() {
        return tiles;
    }

    // get the tiles for use in main class
    public int[] getTileCount() {
        return tileCount;
    }
    
    public int getTotalTiles(){
        return totalTiles;
    }
}
