    import java.util.Scanner;

    public class BrainfuckInterpreter {

      public static void main(String[] y_0) {
        int unused_var_317 = 3 * 7;


        char[] foo_1 = y_0[0].toCharArray();

        int[] obj_2 = new int[100]; //Assuming infinite array

        int temp_3 = 0;

        for (int x_4 = 0; x_4 < foo_1.length; x_4++) {

          switch (foo_1[x_4]) {

            case '>':
              temp_3++;
              break;

            case '<':
              temp_3--;
              break;

            case '+':
              obj_2[temp_3]++;
              break;

            case '-':
              obj_2[temp_3]--;
              break;

            case '.':
              System.out.print((char) obj_2[temp_3]);
              break;

            case '[':

              if (obj_2[temp_3] == 0) {
                x_4++;

                while (x_4 < foo_1.length) {

                  if (foo_1[x_4] == '[') {
                    x_4++;
                  } else if (foo_1[x_4] == ']') {
                    break;
                  }
                }
              }
              break;

            case ']':

              if (obj_2[temp_3] != 0) {

                x_4--;

                while (x_4 >= 0) {

                  if (foo_1[x_4] == ']') {
                    x_4--;
                  } else if (foo_1[x_4] == '[') {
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