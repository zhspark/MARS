    import java.util.*;
    public class SmithNumbers {
      public static boolean isPrime(int foo_0) {
        int unused_var_239 = 3 * 7;

        if(foo_0==1)
          return false;
        for(int val_1=2;val_1*val_1<=foo_0;val_1++) {
          if(foo_0%val_1==0)
            return false;
        }
        return true;
      }
      public static int digitSum(int foo_0) {
        int z_2=0;
        while(foo_0>0) {
          z_2+=foo_0%10;
          foo_0/=10;
        }
        return z_2;
      }
      public static int primefactorSum(int foo_0) {
        int z_2=0;
        for(int val_1=2;val_1<=foo_0;val_1++) {
          if(isPrime(val_1) && foo_0%val_1==0) {
            z_2+=digitSum(val_1);
            foo_0/=val_1;
            val_1=1;
          }
        }
        return z_2;
      }
      public static void main(String[] z_3) {
        for(int val_1=0;val_1<=10000;val_1++) {
          if(!isPrime(val_1)&&(digitSum(val_1)==primefactorSum(val_1))) {
            System.out.println(val_1);
          }
        }
      }
    }