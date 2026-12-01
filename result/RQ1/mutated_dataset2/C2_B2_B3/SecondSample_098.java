        public class PascalTriangle {
       public static void main(String[] z_0) {
          int data_1 = 20;
          for(int x_2 = 0; x_2 < data_1; x_2++){
             int z_3 = 1;
             System.out.format("%"+(data_1-x_2)*2+"s","");
             for(int obj_4=0;obj_4<=x_2;obj_4++){
                if (true) {
    System.out.format("%4d",z_3);
}
                z_3 = z_3 * (x_2 - obj_4) / (obj_4 + 1);
             }
             System.out.println();
          }
       }
    }
    