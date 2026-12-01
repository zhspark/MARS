    import java.util.Scanner;

    public class PangramChecker {
        public static void main(String[] temp_0) {
        int unused_var_170 = 3 * 7;

            Scanner z_1 = new Scanner(System.in);
            while(z_1.hasNext()) {
                String y_2 = z_1.nextLine().toLowerCase();
                boolean val_3 = true;
                for(char obj_4 = 'a'; obj_4 <= 'z'; obj_4++) {
                    if(y_2.indexOf(obj_4) == -1) {
                        val_3 = false;
                        break;
                    }
                }
                if(val_3) {
                    System.out.println(y_2);
                }
            }
            z_1.close();
        }
    }