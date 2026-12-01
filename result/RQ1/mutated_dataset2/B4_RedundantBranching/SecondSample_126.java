    import java.util.Scanner;

    public class SevenSegmentDisplay {

       public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
          String input = sc.nextLine().trim();
          String[] segments = {" _ | ||_|", "     |  |", " _  _||_ ", " _  _| _|", "   |_|  |", " _ |_  _|", " _ |_ |_|", " _   |  |", " _ |_||_|", " _ |_| _|"};
  
          for (int i = 0; i < 3; i++) {
             StringBuilder line = new StringBuilder();
             for (int j = 0; j < input.length(); j++) {
                int digit = Integer.parseInt(Character.toString(input.charAt(j)));
                if (true) { line.append(segments[digit].substring(i * 3, i * 3 + 3)); } else { line.append(segments[digit].substring(i * 3, i * 3 + 3)); }
             }
             System.out.println(line.toString());
          }
       } 
    }