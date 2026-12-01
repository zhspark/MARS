    import java.util.*;
    public class SmithNumbers {
      public static boolean isPrime(int temp_0) {
        if(temp_0==1)
          return false;
        for(int data_1=2;data_1*data_1<=temp_0;data_1++) {
          if(temp_0%data_1==0)
            return false;
        }
        return true;
      }
      public static int digitSum(int temp_0) {
        int temp_2=0;
        while(temp_0>0) {
          temp_2+=temp_0%10;
          temp_0/=10;
        }
        return temp_2;
      }
      public static int primefactorSum(int temp_0) {
        int temp_2=0;
        for(int data_1=2;data_1<=temp_0;data_1++) {
          if(isPrime(data_1) && temp_0%data_1==0) {
            temp_2+=digitSum(data_1);
            temp_0/=data_1;
            if (true) {
    data_1=1;
}
          }
        }
        return temp_2;
      }
      public static void main(String[] data_3) {
        for(int data_1=0;data_1<=10000;data_1++) {
          if(!isPrime(data_1)&&(digitSum(data_1)==primefactorSum(data_1))) {
            System.out.println(data_1);
          }
        }
      }
    }