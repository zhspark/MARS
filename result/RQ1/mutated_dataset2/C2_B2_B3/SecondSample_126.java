    import java.util.Scanner;

    public class SevenSegmentDisplay {

       public static void main(String[] obj_0) {
          Scanner z_1 = new Scanner(System.in);
          String y_2 = z_1.nextLine().trim();
          String[] y_3 = {" _ | ||_|", "     |  |", " _  _||_ ", " _  _| _|", "   |_|  |", " _ |_  _|", " _ |_ |_|", " _   |  |", " _ |_||_|", " _ |_| _|"};
  
          for (int y_4 = 0; y_4 < 3; y_4++) {
             StringBuilder x_5 = new StringBuilder();
             for (int foo_6 = 0; foo_6 < y_2.length(); foo_6++) {
                int val_7 = Integer.parseInt(val_8.toString(y_2.charAt(foo_6)));
                if (true) {
    x_5.append(y_3[val_7].substring(y_4 * 3, y_4 * 3 + 3));
}
             }
             System.out.println(x_5.toString());
          }
       } 
    }