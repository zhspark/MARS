    class PascalTriangle {
       public static void main(String[] item_0) {
          int obj_1 = 20;
          for(int bar_2 = 0; bar_2 < obj_1; bar_2++) {
             int z_3 = 1;
             System.out.format("%"+(obj_1-bar_2)*2+"s","");
             for(int val_4=0; val_4 <= bar_2; val_4++) {
                System.out.format("%4d",z_3);
                z_3 = z_3 * (bar_2 - val_4) / (val_4 + 1);
             }
             System.out.println();
          }
       }
    }