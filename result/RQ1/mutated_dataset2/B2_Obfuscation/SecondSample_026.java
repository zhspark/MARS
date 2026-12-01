    import java.util.Scanner;

    public class Main {
    public static void main(String[] z_0) {
    Scanner data_1 = new Scanner(System.in);

    while (data_1.hasNext()) {

    int temp_2 = data_1.nextInt();
    int obj_3 = data_1.nextInt();
    data_1.nextLine(); // Consume newline left-over

    String[] val_4 = data_1.nextLine().split(" ");
    StringBuilder data_5 = new StringBuilder();
    int x_6 = obj_3;

    // Format first line
    for (String item_7 : val_4) {
    if (item_7.length() <= x_6) {
      data_5.append(item_7).append(" ");
      x_6 -= item_7.length() + 1;
    } else {
      appendSpaces(data_5, temp_2); // initial indentation
      System.out.println(data_5.toString().trim());
      data_5 = new StringBuilder();
      data_5.append(item_7).append(" ");
      x_6 = obj_3 - (item_7.length() + 1);
    }
    }
    appendSpaces(data_5, temp_2);
    System.out.println(data_5.toString().trim());

    // Format remaining lines
    int item_8 = 2;
    while (data_1.hasNextLine()) {
    String obj_9 = data_1.nextLine();
    if (obj_9.isEmpty()) {
      break;
    }
    x_6 = obj_3 + item_8;
    data_5 = new StringBuilder();
    val_4 = obj_9.split(" ");
    for (String item_7 : val_4) {
      if (item_7.length() <= x_6) {
        data_5.append(item_7).append(" ");
        x_6 -= item_7.length() + 1;
      } else {
        appendSpaces(data_5, temp_2 - 1);
        System.out.println(data_5.toString().trim());
        temp_2--;
        obj_3 += 2;
        x_6 = obj_3 - (item_7.length() + 1);
        data_5 = new StringBuilder();
        data_5.append(item_7).append(" ");
      }
    }
    appendSpaces(data_5, temp_2 - 1);
    System.out.println(data_5.toString().trim());
    temp_2--;
    obj_3 += 2;
    item_8 += 2;
    }
    }
    }

    private static void appendSpaces(StringBuilder bar_10, int data_11) {
    for (int temp_2 = 0; temp_2 < data_11; temp_2++) {
    bar_10.append(" ");
    }
    }
    }