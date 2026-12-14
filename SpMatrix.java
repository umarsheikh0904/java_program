import java.util.*;
public class SpMatrix{
    public static void Matrix(int arr[][]){
        int counter=0;
        int maxcounter=arr[0].length*arr.length;
        while(counter<maxcounter){
            int leftCol=0;
        int topRow=0;
        int RightCol=arr[0].length-1; 
        int bottomRow=arr.length-1;
            for(int i=leftCol;i<=RightCol&&(counter<maxcounter);i++){
                System.out.print(arr[topRow][i]+" ");
              counter++;
            }
            topRow++;
             for(int i=topRow;i<=bottomRow&&(counter<maxcounter);i++){
                System.out.print(arr[i][RightCol]+" ");
                counter++;
            }
            RightCol--;
             for(int i=RightCol;i<=leftCol&&(counter<maxcounter);i--){
                System.out.print(arr[bottomRow][i]+" ");
                counter++;
            }
            bottomRow--;
             for(int i=bottomRow;i<=topRow&&(counter<maxcounter);i++){
                System.out.print(arr[i][leftCol]+" ");
                counter++;
            }
            leftCol++;
        }
    }
    public static void main(String[] args){
       int  arr[][]={
            {1,2,3,4,5},
            {6,7,8,9,10},
            {11,12,13,14,15},
            {16,17,18,19,20},
            {21,22,23,24,25}
        };
        Matrix(arr);
    }
}