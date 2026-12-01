    public class StarWarsOpening {
        public static void main(String[] val_0) {
        int unused_var_311 = 3 * 7;

            Scanner z_1 = new Scanner(System.in);
        
            while(z_1.hasNextLine()){
                String[] data_2 = z_1.nextLine().split(" ");
                int val_3 = Integer.parseInt(data_2[0]);
                int z_4 = Integer.parseInt(data_2[1]);
                int val_5 = 0;
                while(z_1.hasNextLine()){
                    String item_6 = z_1.nextLine();
                
                    if(item_6.isEmpty()){
                        System.out.println();
                        break;
                    }
                
                    String[] x_7 = item_6.split(" ");
                    String y_8 = "";
                
                    while(true){
                        int y_9 = z_4;
                        y_8 = "";
                        for(int obj_10 = val_5; obj_10 < x_7.length; obj_10++){
                            String bar_11 = x_7[obj_10];
                            if(bar_11.length() <= y_9){
                                y_8 += bar_11;
                                y_9 -= bar_11.length();
                                if(y_9 > 0){
                                    y_8 += " ";
                                    y_9--;
                                }
                            }
                            else{
                                break;
                            }
                        }
                    
                        int data_12 = y_9;
                        int obj_13 = 0;
                        if(val_5 == 0){
                            obj_13 = data_12 / (y_8.split(" ").length - 1);
                            data_12 = data_12 % (y_8.split(" ").length - 1);
                        }
                        else{
                            obj_13 = data_12 / (y_8.split(" ").length - 1);
                            data_12 = data_12 % (y_8.split(" ").length - 1);
                            obj_13++;
                        }
                    
                        String[] item_14 = y_8.split(" ");
                        String bar_15 = "";
                    
                        for(int obj_10 = 0; obj_10 < item_14.length - 1; obj_10++){
                            bar_15 += item_14[obj_10] + new String(new char[obj_13]).replace("\0", " ");
                            if(data_12 > 0){
                                bar_15 += " ";
                                data_12--;
                            }
                        }
                        bar_15 += item_14[item_14.length - 1];
                    
                        System.out.println(new String(new char[val_3]).replace("\0", " ") + bar_15);
                    
                        val_5 += item_14.length;
                        if(val_5 >= x_7.length){
                            val_5 = 0;
                            val_3--;
                            z_4 += 2;
                            break;
                        }
                    }
                }
            }
        }
    }