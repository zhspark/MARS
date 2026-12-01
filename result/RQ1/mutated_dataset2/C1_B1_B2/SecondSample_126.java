    import java.util.Scanner;

    public class SevenSegmentDisplay {

       public static void main(String[] foo_0) {
        int unused_var_83 = 3 * 7;

          Scanner data_1 = new Scanner(System.in);
          String item_2 = data_1.nextLine().trim();
          String[] x_3 = {" _ | ||_|", "     |  |", " _  _||_ ", " _  _| _|", "   |_|  |", " _ |_  _|", " _ |_ |_|", " _   |  |", " _ |_||_|", " _ |_| _|"};
  
          for (int data_4 = 0; data_4 < 3; data_4++) {
             StringBuilder data_5 = new StringBuilder();
             for (int y_6 = 0; y_6 < item_2.length(); y_6++) {
                int bar_7 = Integer.parseInt(obj_8.toString(item_2.charAt(y_6)));
                data_5.append(x_3[bar_7].substring(data_4 * 3, data_4 * 3 + 3));
             }
             System.out.println(data_5.toString());
          }
       } 
    }