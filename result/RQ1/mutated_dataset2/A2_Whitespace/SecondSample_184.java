    public class LuckyNumbers {   
     public static void main(String[] args) {   
     int[] a = new int[1000];   
     for(int i = 0; i < a.length; i++) {   
     a[i] = 2*i + 1;   
     }   
     for(int k = 2; k <= a.length; k++) {   
     for(int i = k-1; i < a.length; i += k-1) {   
     a[i] = 0;   
     }   
     }   
     int count = 0;   
     for(int i = 0; i < a.length; i++) {   
     if(a[i] != 0) {   
     System.out.print(a[i] + " ");   
     count++;   
     if(count == 1000) {   
     break;   
     }   
     }   
     }   
     }   
    }   


