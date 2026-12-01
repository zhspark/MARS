    import java.util.Scanner;

    public class LevenshteinDistance {
    
        public static void main(String[] y_0) {
            Scanner val_1 = new Scanner(System.in);
        
            while(val_1.hasNextLine()) {
                String[] temp_2 = val_1.nextLine().split(" ");
                int y_3 = calculateLevenshtein(temp_2[0], temp_2[1]);
                System.out.println(y_3);
            }
        
            val_1.close();
        }
    
        public static int calculateLevenshtein(String obj_4, String bar_5) {
            int[][] foo_6 = new int[obj_4.length() + 1][bar_5.length() + 1];
        
            for(int data_7 = 0; data_7 <= obj_4.length(); data_7++) {
                foo_6[data_7][0] = data_7;
            }
        
            for(int temp_8 = 0; temp_8 <= bar_5.length(); temp_8++) {
                foo_6[0][temp_8] = temp_8;
            }
        
            for(int data_7 = 1; data_7 <= obj_4.length(); data_7++) {
                for(int temp_8 = 1; temp_8 <= bar_5.length(); temp_8++) {
                    int z_9 = obj_4.charAt(data_7 - 1) == bar_5.charAt(temp_8 - 1) ? 0 : 1;
                    if (true) {
    foo_6[data_7][temp_8] = Math.min(foo_6[data_7 - 1][temp_8] + 1, 
                        Math.min(foo_6[data_7][temp_8 - 1] + 1, foo_6[data_7 - 1][temp_8 - 1] + z_9));
}
                }
            }
        
            return foo_6[obj_4.length()][bar_5.length()];
        }
    }