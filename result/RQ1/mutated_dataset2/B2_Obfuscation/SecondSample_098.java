        public class PascalTriangle {
       public static void main(String[] y_0) {
          int foo_1 = 20;
          for(int obj_2 = 0; obj_2 < foo_1; obj_2++){
             int data_3 = 1;
             System.out.format("%"+(foo_1-obj_2)*2+"s","");
             for(int bar_4=0;bar_4<=obj_2;bar_4++){
                System.out.format("%4d",data_3);
                data_3 = data_3 * (obj_2 - bar_4) / (bar_4 + 1);
             }
             System.out.println();
          }
       }
    }
    