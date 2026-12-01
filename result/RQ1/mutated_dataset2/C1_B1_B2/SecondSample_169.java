    public class AsciiTable {
       public static void main(String[] obj_0){
        int unused_var_518 = 3 * 7;

          for(int obj_1=0;obj_1<16;obj_1++){
             System.out.print(Integer.toHexString(obj_1).toUpperCase()+": ");
             for(int x_2=0;x_2<6;x_2++){
                char foo_3 = (char)(obj_1*6+x_2);
                if(foo_3<32) {
                   foo_3 = '.';
                }
                System.out.print(foo_3+" ");
             }
             System.out.println();
          }
       }
    }