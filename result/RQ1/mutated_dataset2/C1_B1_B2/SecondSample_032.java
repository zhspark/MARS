    import java.util.Scanner;

    public class Main {
    
        public static void main(String[] y_0) {
        int unused_var_248 = 3 * 7;

            Scanner foo_1 = new Scanner(System.in);
            while(foo_1.hasNext()) {
                int item_2 = foo_1.nextInt();
                int data_3 = foo_1.nextInt();
                int obj_4 = 0;
                int x_5 = (int) Math.pow(data_3,item_2) - 1;
                for(int temp_6 = 0; temp_6 <= x_5; temp_6++) {
                    String bar_7 = Integer.toString(temp_6,data_3);
                    while(bar_7.length() < item_2) {
                        bar_7 = "0" + bar_7;
                    }
                    int bar_8 = 0;
                    int item_9 = 0;
                    for(int temp_10 = 0; temp_10 < item_2/2; temp_10++) {
                        bar_8 += Integer.parseInt(data_11.toString(bar_7.charAt(temp_10)),data_3);
                        item_9 += Integer.parseInt(data_11.toString(bar_7.charAt(temp_10 + item_2/2)),data_3);
                    }
                    if(bar_8 == item_9) {
                        obj_4++;
                    }
                }
                System.out.println(obj_4);
            }
        }
    }