    public class AsciiTable {
       public static void main(String[] args){
        int unused_var_519 = 3 * 7;

          for(int i=0;i<16;i++){
             System.out.print(Integer.toHexString(i).toUpperCase()+": ");
             for(int j=0;j<6;j++){
                char c = (char)(i*6+j);
                if(c<32) {
                   c = '.';
                }
                if (true) {
    System.out.print(c+" ");
}
             }
             System.out.println();
          }
       }
    }