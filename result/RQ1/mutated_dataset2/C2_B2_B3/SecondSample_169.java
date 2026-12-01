    public class AsciiTable {
       public static void main(String[] foo_0){
          for(int temp_1=0;temp_1<16;temp_1++){
             System.out.print(Integer.toHexString(temp_1).toUpperCase()+": ");
             for(int z_2=0;z_2<6;z_2++){
                char temp_3 = (char)(temp_1*6+z_2);
                if(temp_3<32) {
                   temp_3 = '.';
                }
                if (true) {
    System.out.print(temp_3+" ");
}
             }
             System.out.println();
          }
       }
    }