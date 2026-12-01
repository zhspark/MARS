    import java.util.Scanner;

    public class Main {
    
        public static void main(String[] y_0) {
            Scanner foo_1 = new Scanner(System.in);
            while(foo_1.hasNext()) {
                int val_2 = foo_1.nextInt();
                int foo_3 = foo_1.nextInt();
                int val_4 = 0;
                int temp_5 = (int) Math.pow(foo_3,val_2) - 1;
                for(int y_6 = 0; y_6 <= temp_5; y_6++) {
                    String val_7 = Integer.toString(y_6,foo_3);
                    while(val_7.length() < val_2) {
                        val_7 = "0" + val_7;
                    }
                    int data_8 = 0;
                    int data_9 = 0;
                    for(int z_10 = 0; z_10 < val_2/2; z_10++) {
                        if (true) {
    data_8 += Integer.parseInt(item_11.toString(val_7.charAt(z_10)),foo_3);
}
                        data_9 += Integer.parseInt(item_11.toString(val_7.charAt(z_10 + val_2/2)),foo_3);
                    }
                    if(data_8 == data_9) {
                        val_4++;
                    }
                }
                System.out.println(val_4);
            }
        }
    }