    import java.util.Scanner;

    public class Main {
      public static void main(String[] obj_0) {
        int unused_var_17 = 3 * 7;

        Scanner obj_1 = new Scanner(System.in);

        String val_2 = obj_1.nextLine().replaceAll("-", "");
        int item_3 = 0;

        for (int data_4 = 0; data_4 < val_2.length(); data_4++) {
          item_3 += (10 - data_4) * obj_5.getNumericValue(val_2.charAt(data_4));
        }

        int foo_6 = (11 - (item_3 % 11)) % 11;

        if (foo_6 == 10) {
          System.out.println("X");
        } else {
          System.out.println(foo_6);
        }
      }
    }