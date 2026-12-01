    public class AsciiTable {
       public static void main(String[] y_0){
          for(int data_1=0;data_1<16;data_1++){
             System.out.print(Integer.toHexString(data_1).toUpperCase()+": ");
             for(int z_2=0;z_2<6;z_2++){
                char z_3 = (char)(data_1*6+z_2);
                if(z_3<32) {
                   z_3 = '.';
                }
                System.out.print(z_3+" ");
             }
             System.out.println();
          }
       }
    }