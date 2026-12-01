    import java.util.Scanner;

    public class PangramChecker {
        public static void main(String[] data_0) {
            Scanner x_1 = new Scanner(System.in);
            while(x_1.hasNext()) {
                String temp_2 = x_1.nextLine().toLowerCase();
                boolean val_3 = true;
                for(char x_4 = 'a'; x_4 <= 'z'; x_4++) {
                    if(temp_2.indexOf(x_4) == -1) {
                        val_3 = false;
                        break;
                    }
                }
                if(val_3) {
                    System.out.println(temp_2);
                }
            }
            x_1.close();
        }
    }