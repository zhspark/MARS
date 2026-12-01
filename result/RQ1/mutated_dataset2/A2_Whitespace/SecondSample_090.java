    import java.util.Scanner;   
   
    public class Main {   
        public static void main(String[] args) {   
            Scanner sc = new Scanner(System.in);   
            while (sc.hasNext()) {   
                int i = sc.nextInt();   
                int w = sc.nextInt();   
                sc.nextLine();   
                String[] lines = sc.nextLine().split("\\n| ");   
                int lineLen = lines[0].length();   
                String result = "";   
                for (String word : lines) {   
                    if (lineLen + 1 + word.length() <= w) {   
                        result += " " + word;   
                        lineLen += 1 + word.length();   
                    } else {   
                        int numGaps = w - lineLen;   
                        int numWords = result.split(" ").length;   
                        int numFullGaps = numWords == 1 ? numGaps : numGaps / (numWords - 1);   
                        int numExtraGaps = numWords == 1 ? 0 : numGaps % (numWords - 1);   
                        String[] words = result.split(" ");   
                        for (int j = 0; j < words.length; j++) {   
                            if (j == 0) {   
                                result = words[j];   
                            } else if (j < words.length - 1) {   
                                result += " ".repeat(numFullGaps + (j <= numExtraGaps ? 1 : 0)) + words[j];   
                            } else {   
                                result += "  " + words[j];   
                            }   
                        }   
                        result += "\n" + " ".repeat(i) + word;   
                        lineLen = i + word.length();   
                        i--;   
                        w += 2;   
                    }   
                }   
                System.out.println(result);   
            }   
        }   
    }   


