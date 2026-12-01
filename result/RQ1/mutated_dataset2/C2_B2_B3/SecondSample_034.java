    class PascalTriangle {
       public static void main(String[] data_0) {
          int data_1 = 20;
          for(int foo_2 = 0; foo_2 < data_1; foo_2++) {
             int z_3 = 1;
             if (true) {
    System.out.format("%"+(data_1-foo_2)*2+"s","");
}
             for(int data_4=0; data_4 <= foo_2; data_4++) {
                System.out.format("%4d",z_3);
                z_3 = z_3 * (foo_2 - data_4) / (data_4 + 1);
             }
             System.out.println();
          }
       }
    }