    import java.util.Scanner;   
   
    public class Main {   
    public static void main(String[] args) {   
    Scanner sc = new Scanner(System.in);   
   
    while (sc.hasNext()) {   
   
    int i = sc.nextInt();   
    int w = sc.nextInt();   
    sc.nextLine(); // Consume newline left-over   
   
    String[] words = sc.nextLine().split(" ");   
    StringBuilder line = new StringBuilder();   
    int remaining = w;   
   
    // Format first line   
    for (String word : words) {   
    if (word.length() <= remaining) {   
      line.append(word).append(" ");   
      remaining -= word.length() + 1;   
    } else {   
      appendSpaces(line, i); // initial indentation   
      System.out.println(line.toString().trim());   
      line = new StringBuilder();   
      line.append(word).append(" ");   
      remaining = w - (word.length() + 1);   
    }   
    }   
    appendSpaces(line, i);   
    System.out.println(line.toString().trim());   
   
    // Format remaining lines   
    int increases = 2;   
    while (sc.hasNextLine()) {   
    String input = sc.nextLine();   
    if (input.isEmpty()) {   
      break;   
    }   
    remaining = w + increases;   
    line = new StringBuilder();   
    words = input.split(" ");   
    for (String word : words) {   
      if (word.length() <= remaining) {   
        line.append(word).append(" ");   
        remaining -= word.length() + 1;   
      } else {   
        appendSpaces(line, i - 1);   
        System.out.println(line.toString().trim());   
        i--;   
        w += 2;   
        remaining = w - (word.length() + 1);   
        line = new StringBuilder();   
        line.append(word).append(" ");   
      }   
    }   
    appendSpaces(line, i - 1);   
    System.out.println(line.toString().trim());   
    i--;   
    w += 2;   
    increases += 2;   
    }   
    }   
    }   
   
    private static void appendSpaces(StringBuilder sb, int count) {   
    for (int i = 0; i < count; i++) {   
    sb.append(" ");   
    }   
    }   
    }   


