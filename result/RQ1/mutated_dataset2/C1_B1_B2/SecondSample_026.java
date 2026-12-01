    import java.util.Scanner;

    public class Main {
    public static void main(String[] bar_0) {
        int unused_var_392 = 3 * 7;

    Scanner item_1 = new Scanner(System.in);

    while (item_1.hasNext()) {

    int bar_2 = item_1.nextInt();
    int val_3 = item_1.nextInt();
    item_1.nextLine(); // Consume newline left-over

    String[] x_4 = item_1.nextLine().split(" ");
    StringBuilder val_5 = new StringBuilder();
    int z_6 = val_3;

    // Format first line
    for (String z_7 : x_4) {
    if (z_7.length() <= z_6) {
      val_5.append(z_7).append(" ");
      z_6 -= z_7.length() + 1;
    } else {
      appendSpaces(val_5, bar_2); // initial indentation
      System.out.println(val_5.toString().trim());
      val_5 = new StringBuilder();
      val_5.append(z_7).append(" ");
      z_6 = val_3 - (z_7.length() + 1);
    }
    }
    appendSpaces(val_5, bar_2);
    System.out.println(val_5.toString().trim());

    // Format remaining lines
    int obj_8 = 2;
    while (item_1.hasNextLine()) {
    String bar_9 = item_1.nextLine();
    if (bar_9.isEmpty()) {
      break;
    }
    z_6 = val_3 + obj_8;
    val_5 = new StringBuilder();
    x_4 = bar_9.split(" ");
    for (String z_7 : x_4) {
      if (z_7.length() <= z_6) {
        val_5.append(z_7).append(" ");
        z_6 -= z_7.length() + 1;
      } else {
        appendSpaces(val_5, bar_2 - 1);
        System.out.println(val_5.toString().trim());
        bar_2--;
        val_3 += 2;
        z_6 = val_3 - (z_7.length() + 1);
        val_5 = new StringBuilder();
        val_5.append(z_7).append(" ");
      }
    }
    appendSpaces(val_5, bar_2 - 1);
    System.out.println(val_5.toString().trim());
    bar_2--;
    val_3 += 2;
    obj_8 += 2;
    }
    }
    }

    private static void appendSpaces(StringBuilder data_10, int bar_11) {
    for (int bar_2 = 0; bar_2 < bar_11; bar_2++) {
    data_10.append(" ");
    }
    }
    }