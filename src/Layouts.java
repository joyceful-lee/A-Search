import java.util.Arrays;

public class Layouts {

    public char[] getEl(int option){
        // following values are 1s
       // 12 8 4 0 1 2 3;
       // 0 1 2 3 7 11 15;
       // 3 7 11 15 14 13 12;
       // 15 14 13 12 8 4 0;
        char[] elLayout = new char[16];
        switch(option){
            case(0):
                for(int i = 0; i< elLayout.length; i++){
                    if(i == 4 || i == 12 || i == 8 || i == 0 || i == 1 || i == 2 || i == 3)
                        elLayout[i] = '1';
                    else
                        elLayout[i] = '0';
                }
                break;
            case(1):
                for(int i = 0; i< elLayout.length; i++){
                    if(i == 0 || i == 1 || i == 2 || i == 3 || i == 7 || i == 11 || i == 15)
                        elLayout[i] = '1';
                    else
                        elLayout[i] = '0';
                }
                break;
            case(2):
                for(int i = 0; i< elLayout.length; i++){
                    if(i == 3 || i == 7 || i == 11 || i == 15 || i == 14 || i == 13 || i == 12)
                        elLayout[i] = '1';
                    else
                        elLayout[i] = '0';
                }
                break;
            case(3):
                for(int i = 0; i< elLayout.length; i++){
                    if(i == 15 || i == 14 || i == 13 || i == 12 || i == 8 || i == 4 || i == 0)
                        elLayout[i] = '1';
                    else
                        elLayout[i] = '0';
                }
                break;
        }
        return elLayout;
    }

    public char[] getFull(){
        //0 - 15 = all 1s
        char[] fullLayout = new char[16];
        Arrays.fill(fullLayout, '1');
        return fullLayout;
    }

    public char[] getOuter(){
        //following values are 1s
        // 0 1 2 3 7 11 15 14 13 12 8 4
        char[] outerLayout = new char[16];
        for(int i = 0; i< outerLayout.length; i++){
            if(i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 7 || 
                    i == 8 || i == 11 || i == 12 || i == 13 || i == 14 || i == 15)
                outerLayout[i] = '1';
            else
                outerLayout[i] = '0';
        }
        return outerLayout;
    }
    
    public char[] getEmptyLayout(){
        char[] emptyLayout = new char[16];
        Arrays.fill(emptyLayout, '0');
        return emptyLayout;
    }
    
}
