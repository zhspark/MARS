    import java.util.Scanner;

    public class LevenshteinDistance {
    
        public static void main(String[] temp_0) {
            Scanner data_1 = new Scanner(System.in);
        
            while(data_1.hasNextLine()) {
                String[] item_2 = data_1.nextLine().split(" ");
                int x_3 = calculateLevenshtein(item_2[0], item_2[1]);
                System.out.println(x_3);
            }
        
            data_1.close();
        }
    
        public static int calculateLevenshtein(String obj_4, String foo_5) {
            int[][] item_6 = new int[obj_4.length() + 1][foo_5.length() + 1];
        
            for(int val_7 = 0; val_7 <= obj_4.length(); val_7++) {
                item_6[val_7][0] = val_7;
            }
        
            for(int y_8 = 0; y_8 <= foo_5.length(); y_8++) {
                item_6[0][y_8] = y_8;
            }
        
            for(int val_7 = 1; val_7 <= obj_4.length(); val_7++) {
                for(int y_8 = 1; y_8 <= foo_5.length(); y_8++) {
                    int bar_9 = obj_4.charAt(val_7 - 1) == foo_5.charAt(y_8 - 1) ? 0 : 1;
                    item_6[val_7][y_8] = Math.min(item_6[val_7 - 1][y_8] + 1, 
                        Math.min(item_6[val_7][y_8 - 1] + 1, item_6[val_7 - 1][y_8 - 1] + bar_9));
                }
            }
        
            return item_6[obj_4.length()][foo_5.length()];
        }
    }