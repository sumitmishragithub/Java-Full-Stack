package PatternUsingRecursion;

//1.Square star pattern


// public class Patternrecursion {
//     static void printColumn(int starCount){
//       if(starCount==0)
//       {
//         return;
//       }
//         System.out.print("*");
//         printColumn(starCount-1);

//     }
//     static void printRow(int rowCount,int colCount){
//         if(rowCount==0)
//         {
//             return;
//         }
//         printColumn(colCount);
//         System.out.println();
//         printRow(rowCount-1,colCount);
//     }
//    public static void main(String[] args) {
//     Patternrecursion.printRow(5,5);

//    } 
// }

//2.Right triangle star pattern

// public class Patternrecursion {
//     static void printColumn(int starCount){
//       if(starCount==0)
//       {
//         return;
//       }
//         System.out.print("*");
//         printColumn(starCount-1);

//     }
//     static void printRow(int rowCount,int colCount){
//         if(rowCount==0)
//         {
//             return;
//         }
//         printColumn(colCount);
//         System.out.println();
//         printRow(rowCount-1,colCount+1);
//     }
//    public static void main(String[] args) {
//     Patternrecursion.printRow(5,1);

//    } 
// }

//3.inverted right triangle star pattern


public class Patternrecursion {
    static void printColumn(int starCount){
      if(starCount==0)
      {
        return;
      }
        System.out.print("*");
        printColumn(starCount-1);

    }
    static void printRow(int rowCount,int colCount){
        if(rowCount==0)
        {
            return;
        }
        printColumn(colCount);
        System.out.println();
        printRow(rowCount-1,colCount-1);
    }
   public static void main(String[] args) {
    Patternrecursion.printRow(5,5);

   } 
}
