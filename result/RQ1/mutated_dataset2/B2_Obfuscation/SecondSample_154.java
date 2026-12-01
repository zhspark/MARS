    public class StarWarsOpening {
        public static void main(String[] obj_0) {
            Scanner z_1 = new Scanner(System.in);
        
            while(z_1.hasNextLine()){
                String[] val_2 = z_1.nextLine().split(" ");
                int foo_3 = Integer.parseInt(val_2[0]);
                int x_4 = Integer.parseInt(val_2[1]);
                int val_5 = 0;
                while(z_1.hasNextLine()){
                    String temp_6 = z_1.nextLine();
                
                    if(temp_6.isEmpty()){
                        System.out.println();
                        break;
                    }
                
                    String[] bar_7 = temp_6.split(" ");
                    String temp_8 = "";
                
                    while(true){
                        int bar_9 = x_4;
                        temp_8 = "";
                        for(int foo_10 = val_5; foo_10 < bar_7.length; foo_10++){
                            String x_11 = bar_7[foo_10];
                            if(x_11.length() <= bar_9){
                                temp_8 += x_11;
                                bar_9 -= x_11.length();
                                if(bar_9 > 0){
                                    temp_8 += " ";
                                    bar_9--;
                                }
                            }
                            else{
                                break;
                            }
                        }
                    
                        int obj_12 = bar_9;
                        int x_13 = 0;
                        if(val_5 == 0){
                            x_13 = obj_12 / (temp_8.split(" ").length - 1);
                            obj_12 = obj_12 % (temp_8.split(" ").length - 1);
                        }
                        else{
                            x_13 = obj_12 / (temp_8.split(" ").length - 1);
                            obj_12 = obj_12 % (temp_8.split(" ").length - 1);
                            x_13++;
                        }
                    
                        String[] obj_14 = temp_8.split(" ");
                        String z_15 = "";
                    
                        for(int foo_10 = 0; foo_10 < obj_14.length - 1; foo_10++){
                            z_15 += obj_14[foo_10] + new String(new char[x_13]).replace("\0", " ");
                            if(obj_12 > 0){
                                z_15 += " ";
                                obj_12--;
                            }
                        }
                        z_15 += obj_14[obj_14.length - 1];
                    
                        System.out.println(new String(new char[foo_3]).replace("\0", " ") + z_15);
                    
                        val_5 += obj_14.length;
                        if(val_5 >= bar_7.length){
                            val_5 = 0;
                            foo_3--;
                            x_4 += 2;
                            break;
                        }
                    }
                }
            }
        }
    }