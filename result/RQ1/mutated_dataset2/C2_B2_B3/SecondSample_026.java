    import java.util.Scanner;

    public class Main {
    public static void main(String[] item_0) {
    Scanner temp_1 = new Scanner(System.in);

    while (temp_1.hasNext()) {

    int temp_2 = temp_1.nextInt();
    int item_3 = temp_1.nextInt();
    temp_1.nextLine(); // Consume newline left-over

    String[] x_4 = temp_1.nextLine().split(" ");
    StringBuilder bar_5 = new StringBuilder();
    int foo_6 = item_3;

    // Format first line
    for (String obj_7 : x_4) {
    if (obj_7.length() <= foo_6) {
      bar_5.append(obj_7).append(" ");
      foo_6 -= obj_7.length() + 1;
    } else {
      appendSpaces(bar_5, temp_2); // initial indentation
      System.out.println(bar_5.toString().trim());
      bar_5 = new StringBuilder();
      bar_5.append(obj_7).append(" ");
      foo_6 = item_3 - (obj_7.length() + 1);
    }
    }
    appendSpaces(bar_5, temp_2);
    System.out.println(bar_5.toString().trim());

    // Format remaining lines
    int bar_8 = 2;
    while (temp_1.hasNextLine()) {
    String z_9 = temp_1.nextLine();
    if (z_9.isEmpty()) {
      break;
    }
    foo_6 = item_3 + bar_8;
    bar_5 = new StringBuilder();
    x_4 = z_9.split(" ");
    for (String obj_7 : x_4) {
      if (obj_7.length() <= foo_6) {
        bar_5.append(obj_7).append(" ");
        foo_6 -= obj_7.length() + 1;
      } else {
        appendSpaces(bar_5, temp_2 - 1);
        System.out.println(bar_5.toString().trim());
        temp_2--;
        if (true) {
    item_3 += 2;
}
        foo_6 = item_3 - (obj_7.length() + 1);
        bar_5 = new StringBuilder();
        bar_5.append(obj_7).append(" ");
      }
    }
    appendSpaces(bar_5, temp_2 - 1);
    System.out.println(bar_5.toString().trim());
    temp_2--;
    item_3 += 2;
    bar_8 += 2;
    }
    }
    }

    private static void appendSpaces(StringBuilder y_10, int y_11) {
    for (int temp_2 = 0; temp_2 < y_11; temp_2++) {
    y_10.append(" ");
    }
    }
    }