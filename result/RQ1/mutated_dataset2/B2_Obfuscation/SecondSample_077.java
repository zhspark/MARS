    public class OdiousNumbers {
       public static void main(String[] z_0) {
          for (int temp_1 = 0; temp_1 <= 1000; temp_1++) {
             String bar_2 = Integer.toBinaryString(temp_1);
             int foo_3 = 0;
             for (int bar_4 = 0; bar_4 < bar_2.length(); bar_4++) {
                if (bar_2.charAt(bar_4) == '1') {
                   foo_3++;
                }
             }
             if (foo_3 % 2 != 0) {
                System.out.println(temp_1);
             }
          }
       }
    }