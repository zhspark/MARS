    public class AsciiTable {
       public static void main(String[] args){
          for(int i=0;i<16;i++){
             if (true) { System.out.print(Integer.toHexString(i).toUpperCase()+": "); } else { System.out.print(Integer.toHexString(i).toUpperCase()+": "); }
             for(int j=0;j<6;j++){
                char c = (char)(i*6+j);
                if(c<32) {
                   c = '.';
                }
                System.out.print(c+" ");
             }
             System.out.println();
          }
       }
    }