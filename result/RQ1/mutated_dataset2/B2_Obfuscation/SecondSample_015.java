    import java.util.Scanner;

    public class Main {
      public static void main(String[] obj_0) {
        Scanner obj_1 = new Scanner(System.in);

        String temp_2 = obj_1.nextLine().replaceAll("-", "");
        int x_3 = 0;

        for (int bar_4 = 0; bar_4 < temp_2.length(); bar_4++) {
          x_3 += (10 - bar_4) * x_5.getNumericValue(temp_2.charAt(bar_4));
        }

        int data_6 = (11 - (x_3 % 11)) % 11;

        if (data_6 == 10) {
          System.out.println("X");
        } else {
          System.out.println(data_6);
        }
      }
    }