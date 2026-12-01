    import java.util.Scanner;

    public class PangramChecker {
        public static void main(String[] data_0) {
            Scanner y_1 = new Scanner(System.in);
            while(y_1.hasNext()) {
                String z_2 = y_1.nextLine().toLowerCase();
                boolean z_3 = true;
                for(char foo_4 = 'a'; foo_4 <= 'z'; foo_4++) {
                    if(z_2.indexOf(foo_4) == -1) {
                        if (true) {
    z_3 = false;
}
                        break;
                    }
                }
                if(z_3) {
                    System.out.println(z_2);
                }
            }
            y_1.close();
        }
    }