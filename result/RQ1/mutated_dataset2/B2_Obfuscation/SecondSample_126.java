    import java.util.Scanner;

    public class SevenSegmentDisplay {

       public static void main(String[] y_0) {
          Scanner y_1 = new Scanner(System.in);
          String temp_2 = y_1.nextLine().trim();
          String[] bar_3 = {" _ | ||_|", "     |  |", " _  _||_ ", " _  _| _|", "   |_|  |", " _ |_  _|", " _ |_ |_|", " _   |  |", " _ |_||_|", " _ |_| _|"};
  
          for (int bar_4 = 0; bar_4 < 3; bar_4++) {
             StringBuilder temp_5 = new StringBuilder();
             for (int obj_6 = 0; obj_6 < temp_2.length(); obj_6++) {
                int y_7 = Integer.parseInt(z_8.toString(temp_2.charAt(obj_6)));
                temp_5.append(bar_3[y_7].substring(bar_4 * 3, bar_4 * 3 + 3));
             }
             System.out.println(temp_5.toString());
          }
       } 
    }