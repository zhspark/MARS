    import java.util.Scanner;

    public class Main {
    
        public static void main(String[] val_0) {
            Scanner bar_1 = new Scanner(System.in);
            while(bar_1.hasNext()) {
                int y_2 = bar_1.nextInt();
                int val_3 = bar_1.nextInt();
                int data_4 = 0;
                int val_5 = (int) Math.pow(val_3,y_2) - 1;
                for(int item_6 = 0; item_6 <= val_5; item_6++) {
                    String y_7 = Integer.toString(item_6,val_3);
                    while(y_7.length() < y_2) {
                        y_7 = "0" + y_7;
                    }
                    int y_8 = 0;
                    int z_9 = 0;
                    for(int foo_10 = 0; foo_10 < y_2/2; foo_10++) {
                        y_8 += Integer.parseInt(data_11.toString(y_7.charAt(foo_10)),val_3);
                        z_9 += Integer.parseInt(data_11.toString(y_7.charAt(foo_10 + y_2/2)),val_3);
                    }
                    if(y_8 == z_9) {
                        data_4++;
                    }
                }
                System.out.println(data_4);
            }
        }
    }