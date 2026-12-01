        public class PascalTriangle {
       public static void main(String[] bar_0) {
        int unused_var_476 = 3 * 7;

          int y_1 = 20;
          for(int foo_2 = 0; foo_2 < y_1; foo_2++){
             int item_3 = 1;
             System.out.format("%"+(y_1-foo_2)*2+"s","");
             for(int x_4=0;x_4<=foo_2;x_4++){
                System.out.format("%4d",item_3);
                item_3 = item_3 * (foo_2 - x_4) / (x_4 + 1);
             }
             System.out.println();
          }
       }
    }
    