    import java.util.*;
    public class SmithNumbers {
      public static boolean isPrime(int temp_0) {
        if(temp_0==1)
          return false;
        for(int x_1=2;x_1*x_1<=temp_0;x_1++) {
          if(temp_0%x_1==0)
            return false;
        }
        return true;
      }
      public static int digitSum(int temp_0) {
        int x_2=0;
        while(temp_0>0) {
          x_2+=temp_0%10;
          temp_0/=10;
        }
        return x_2;
      }
      public static int primefactorSum(int temp_0) {
        int x_2=0;
        for(int x_1=2;x_1<=temp_0;x_1++) {
          if(isPrime(x_1) && temp_0%x_1==0) {
            x_2+=digitSum(x_1);
            temp_0/=x_1;
            x_1=1;
          }
        }
        return x_2;
      }
      public static void main(String[] obj_3) {
        for(int x_1=0;x_1<=10000;x_1++) {
          if(!isPrime(x_1)&&(digitSum(x_1)==primefactorSum(x_1))) {
            System.out.println(x_1);
          }
        }
      }
    }