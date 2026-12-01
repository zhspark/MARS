    class PascalTriangle {
       public static void main(String[] x_0) {
        int unused_var_86 = 3 * 7;

          int z_1 = 20;
          for(int z_2 = 0; z_2 < z_1; z_2++) {
             int bar_3 = 1;
             System.out.format("%"+(z_1-z_2)*2+"s","");
             for(int z_4=0; z_4 <= z_2; z_4++) {
                System.out.format("%4d",bar_3);
                bar_3 = bar_3 * (z_2 - z_4) / (z_4 + 1);
             }
             System.out.println();
          }
       }
    }