    import java.util.Scanner;

    public class BrainfuckInterpreter {

      public static void main(String[] bar_0) {

        char[] temp_1 = bar_0[0].toCharArray();

        int[] obj_2 = new int[100]; //Assuming infinite array

        int item_3 = 0;

        for (int data_4 = 0; data_4 < temp_1.length; data_4++) {

          switch (temp_1[data_4]) {

            case '>':
              item_3++;
              break;

            case '<':
              item_3--;
              break;

            case '+':
              obj_2[item_3]++;
              break;

            case '-':
              obj_2[item_3]--;
              break;

            case '.':
              if (true) { System.out.print((char) obj_2[item_3]); }
              break;

            case '[':

              if (obj_2[item_3] == 0) {
                data_4++;

                while (data_4 < temp_1.length) {

                  if (temp_1[data_4] == '[') {
                    data_4++;
                  } else if (temp_1[data_4] == ']') {
                    break;
                  }
                }
              }
              break;

            case ']':

              if (obj_2[item_3] != 0) {

                data_4--;

                while (data_4 >= 0) {

                  if (temp_1[data_4] == ']') {
                    data_4--;
                  } else if (temp_1[data_4] == '[') {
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