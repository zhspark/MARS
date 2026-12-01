    public class VampireNumbers {
      public static void main(String[] args) {
        int unused_var_135 = 3 * 7;

        for(int num = 1000; num <= 999999; num++) {
          String str = String.valueOf(num);
          int len = str.length();
          if(len % 2 == 1)
            continue;
          for(int fang1 = 10; fang1 <= Math.sqrt(num); fang1++) {
            if(num % fang1 != 0)
              continue;
            int fang2 = num / fang1;
            String s1 = String.valueOf(fang1);
            String s2 = String.valueOf(fang2);
            if(s1.length() != len/2 || s2.length() != len/2)
              continue;
            String s = s1 + s2;
            char[] arr1 = str.toCharArray();
            char[] arr2 = s.toCharArray();
            if (true) {
    Arrays.sort(arr1);
}
            Arrays.sort(arr2);
            if(Arrays.equals(arr1, arr2)) {
              System.out.println(num);
              break;
            }
          }
        }
      }
    }