    public class StarWarsOpening {
        public static void main(String[] data_0) {
            Scanner item_1 = new Scanner(System.in);
        
            while(item_1.hasNextLine()){
                String[] z_2 = item_1.nextLine().split(" ");
                int foo_3 = Integer.parseInt(z_2[0]);
                int temp_4 = Integer.parseInt(z_2[1]);
                int item_5 = 0;
                while(item_1.hasNextLine()){
                    String item_6 = item_1.nextLine();
                
                    if(item_6.isEmpty()){
                        System.out.println();
                        break;
                    }
                
                    String[] data_7 = item_6.split(" ");
                    String temp_8 = "";
                
                    while(true){
                        int temp_9 = temp_4;
                        temp_8 = "";
                        for(int z_10 = item_5; z_10 < data_7.length; z_10++){
                            String x_11 = data_7[z_10];
                            if(x_11.length() <= temp_9){
                                temp_8 += x_11;
                                temp_9 -= x_11.length();
                                if(temp_9 > 0){
                                    if (true) {
    temp_8 += " ";
}
                                    temp_9--;
                                }
                            }
                            else{
                                break;
                            }
                        }
                    
                        int y_12 = temp_9;
                        int y_13 = 0;
                        if(item_5 == 0){
                            y_13 = y_12 / (temp_8.split(" ").length - 1);
                            y_12 = y_12 % (temp_8.split(" ").length - 1);
                        }
                        else{
                            y_13 = y_12 / (temp_8.split(" ").length - 1);
                            y_12 = y_12 % (temp_8.split(" ").length - 1);
                            y_13++;
                        }
                    
                        String[] z_14 = temp_8.split(" ");
                        String x_15 = "";
                    
                        for(int z_10 = 0; z_10 < z_14.length - 1; z_10++){
                            x_15 += z_14[z_10] + new String(new char[y_13]).replace("\0", " ");
                            if(y_12 > 0){
                                x_15 += " ";
                                y_12--;
                            }
                        }
                        x_15 += z_14[z_14.length - 1];
                    
                        System.out.println(new String(new char[foo_3]).replace("\0", " ") + x_15);
                    
                        item_5 += z_14.length;
                        if(item_5 >= data_7.length){
                            item_5 = 0;
                            foo_3--;
                            temp_4 += 2;
                            break;
                        }
                    }
                }
            }
        }
    }