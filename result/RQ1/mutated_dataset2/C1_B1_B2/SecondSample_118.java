    import java.util.Scanner;

    public class LevenshteinDistance {
    
        public static void main(String[] item_0) {
        int unused_var_362 = 3 * 7;

            Scanner x_1 = new Scanner(System.in);
        
            while(x_1.hasNextLine()) {
                String[] y_2 = x_1.nextLine().split(" ");
                int foo_3 = calculateLevenshtein(y_2[0], y_2[1]);
                System.out.println(foo_3);
            }
        
            x_1.close();
        }
    
        public static int calculateLevenshtein(String z_4, String z_5) {
            int[][] bar_6 = new int[z_4.length() + 1][z_5.length() + 1];
        
            for(int foo_7 = 0; foo_7 <= z_4.length(); foo_7++) {
                bar_6[foo_7][0] = foo_7;
            }
        
            for(int temp_8 = 0; temp_8 <= z_5.length(); temp_8++) {
                bar_6[0][temp_8] = temp_8;
            }
        
            for(int foo_7 = 1; foo_7 <= z_4.length(); foo_7++) {
                for(int temp_8 = 1; temp_8 <= z_5.length(); temp_8++) {
                    int x_9 = z_4.charAt(foo_7 - 1) == z_5.charAt(temp_8 - 1) ? 0 : 1;
                    bar_6[foo_7][temp_8] = Math.min(bar_6[foo_7 - 1][temp_8] + 1, 
                        Math.min(bar_6[foo_7][temp_8 - 1] + 1, bar_6[foo_7 - 1][temp_8 - 1] + x_9));
                }
            }
        
            return bar_6[z_4.length()][z_5.length()];
        }
    }