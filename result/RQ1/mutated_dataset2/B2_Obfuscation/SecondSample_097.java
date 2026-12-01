    public class LeapYear {
       public static void main(String[] data_0) {
          int temp_1 = 1800;
          int foo_2 = 2400;
          for(int val_3=temp_1; val_3<=foo_2; val_3++) {
             if (val_3 % 4 == 0) {
                if (val_3 % 100 == 0) {
                   if (val_3 % 400 == 0) {
                      System.out.print(val_3 + ", ");
                   }
                }
                else {
                   System.out.print(val_3 + ", ");
                }
             }
          }
       }
    }