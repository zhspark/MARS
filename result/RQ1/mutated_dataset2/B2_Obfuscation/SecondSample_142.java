    import java.util.Scanner;

    public class BrainfuckInterpreter {

      public static void main(String[] y_0) {

        char[] x_1 = y_0[0].toCharArray();

        int[] z_2 = new int[100]; //Assuming infinite array

        int bar_3 = 0;

        for (int x_4 = 0; x_4 < x_1.length; x_4++) {

          switch (x_1[x_4]) {

            case '>':
              bar_3++;
              break;

            case '<':
              bar_3--;
              break;

            case '+':
              z_2[bar_3]++;
              break;

            case '-':
              z_2[bar_3]--;
              break;

            case '.':
              System.out.print((char) z_2[bar_3]);
              break;

            case '[':

              if (z_2[bar_3] == 0) {
                x_4++;

                while (x_4 < x_1.length) {

                  if (x_1[x_4] == '[') {
                    x_4++;
                  } else if (x_1[x_4] == ']') {
                    break;
                  }
                }
              }
              break;

            case ']':

              if (z_2[bar_3] != 0) {

                x_4--;

                while (x_4 >= 0) {

                  if (x_1[x_4] == ']') {
                    x_4--;
                  } else if (x_1[x_4] == '[') {
                    break;
                  }
                }
              }
              break;

            default:
              break;
          }
        }
      }
    }