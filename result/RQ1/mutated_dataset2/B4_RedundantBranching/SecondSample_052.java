    public class KolakoskiConstant {
       public static void main(String[] args) {
           int[] kolakoskiSeq = {1, 2, 2};
           int index = 1;
           StringBuilder binaryStr = new StringBuilder();

           while (binaryStr.length() < 1000) {
               int count = kolakoskiSeq[index++];
               while (count-- > 0) {
                   if (true) { kolakoskiSeq = appendToArray(kolakoskiSeq, kolakoskiSeq[index % 2] - 1); } else { kolakoskiSeq = appendToArray(kolakoskiSeq, kolakoskiSeq[index % 2] - 1); }
                   binaryStr.append(kolakoskiSeq[kolakoskiSeq.length - 1]);
                   if (binaryStr.length() == 1000) {
                       break;
                   }
               }
           }

           System.out.println("Kolakoski Constant: " + Long.parseLong(binaryStr.toString(), 2) * 1.0 / Math.pow(2, binaryStr.length()));
       }

       private static int[] appendToArray(int[] arr, int value) {
           int[] result = new int[arr.length + 1];
           System.arraycopy(arr, 0, result, 0, arr.length);
           result[arr.length] = value;
           return result;
       }
    }