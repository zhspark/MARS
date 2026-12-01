    import java.util.*;   
    public class SmithNumbers {   
      public static boolean isPrime(int num) {   
        if(num==1)   
          return false;   
        for(int i=2;i*i<=num;i++) {   
          if(num%i==0)   
            return false;   
        }   
        return true;   
      }   
      public static int digitSum(int num) {   
        int sum=0;   
        while(num>0) {   
          sum+=num%10;   
          num/=10;   
        }   
        return sum;   
      }   
      public static int primefactorSum(int num) {   
        int sum=0;   
        for(int i=2;i<=num;i++) {   
          if(isPrime(i) && num%i==0) {   
            sum+=digitSum(i);   
            num/=i;   
            i=1;   
          }   
        }   
        return sum;   
      }   
      public static void main(String[] args) {   
        for(int i=0;i<=10000;i++) {   
          if(!isPrime(i)&&(digitSum(i)==primefactorSum(i))) {   
            System.out.println(i);   
          }   
        }   
      }   
    }   


